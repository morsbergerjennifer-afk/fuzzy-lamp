import java.util.Random;

public class GeneticAlgorithm {

    // Parameters
    private static final int POPULATION_SIZE = 50;
    private static final int MAX_GENERATIONS = 100;
    private static final double MUTATION_RATE = 0.05;
    private static final int WATER_SIZE_MIN = 1;
    private static final int WATER_SIZE_MAX = 65536;

    public static void main(String[] args) {
        Random random = new Random();
        int[] population = new int[POPULATION_SIZE];

        // Initialize population with random values
        for (int i = 0; i < POPULATION_SIZE; i++) {
            population[i] = random.nextInt(WATER_SIZE_MAX - WATER_SIZE_MIN + 1) + WATER_SIZE_MIN;
        }

        // Run the genetic algorithm
        for (int generation = 0; generation < MAX_GENERATIONS; generation++) {
            // Evaluate fitness for each chromosome
            double[] fitness = new double[POPULATION_SIZE];
            for (int i = 0; i < POPULATION_SIZE; i++) {
                fitness[i] = calculateFitness(population[i]);
            }

            // Select parents
            int[] parents = selectParents(population, fitness);

            // Create the next generation
            int[] newPopulation = new int[POPULATION_SIZE];
            for (int i = 0; i < POPULATION_SIZE; i += 2) {
                int parent1 = parents[random.nextInt(parents.length)];
                int parent2 = parents[random.nextInt(parents.length)];
                int[] children = crossover(parent1, parent2, random);
                newPopulation[i] = children[0];
                if (i + 1 < POPULATION_SIZE) {
                    newPopulation[i + 1] = children[1];
                }
            }

            // Apply mutation
            for (int i = 0; i < POPULATION_SIZE; i++) {
                if (random.nextDouble() < MUTATION_RATE) {
                    newPopulation[i] = mutate(newPopulation[i], random);
                }
            }

            // Replace the old population
            population = newPopulation;
        }

        // Find the best solution in the final population
        int bestSolution = population[0];
        double bestFitness = calculateFitness(bestSolution);
        for (int i = 1; i < POPULATION_SIZE; i++) {
            double currentFitness = calculateFitness(population[i]);
            if (currentFitness > bestFitness) {
                bestSolution = population[i];
                bestFitness = currentFitness;
            }
        }

        // Output the result
        System.out.println("Optimal water system size: " + bestSolution + " kiloliters");
        System.out.println("Health: " + bestFitness);
    }

    // Fitness function based on the provided rules
    private static double calculateFitness(int waterSize) {
        if (waterSize < 1000) {
            return 0.0;
        } else if (waterSize > 10000) {
            return 0.5;
        } else {
            return (waterSize + 150) / 140.0;
        }
    }

    // Parent selection using roulette wheel selection
    private static int[] selectParents(int[] population, double[] fitness) {
        int[] parents = new int[POPULATION_SIZE];
        double totalFitness = 0.0;
        for (double fit : fitness) {
            totalFitness += fit;
        }

        for (int i = 0; i < POPULATION_SIZE; i++) {
            double rand = Math.random() * totalFitness;
            double cumulative = 0.0;
            for (int j = 0; j < population.length; j++) {
                cumulative += fitness[j];
                if (cumulative >= rand) {
                    parents[i] = population[j];
                    break;
                }
            }
        }
        return parents;
    }

    // Single-point crossover
    private static int[] crossover(int parent1, int parent2, Random random) {
        int crossoverPoint = random.nextInt(16); // Assume 16-bit integers
        int mask = (1 << crossoverPoint) - 1;

        int child1 = (parent1 & mask) | (parent2 & ~mask);
        int child2 = (parent2 & mask) | (parent1 & ~mask);

        return new int[]{child1, child2};
    }

    // Mutation by flipping a single bit
    private static int mutate(int value, Random random) {
        int bit = random.nextInt(16); // Mutate one bit in the range of a 16-bit integer
        return value ^ (1 << bit);
    }
}
