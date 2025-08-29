package AICW;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Stack;
/*
 * Data structures used;
 * char[9] - state representation
 * char[][9] - list of states 
 * Stack<char[][]> - to store explored states to be backtracking 
 * HashMap<String, Integer> - to store states for easy and quick comparisons 
 * ArrayList<char[]> - list to store the states generated from a given start state
 * HashSet<String> - to store states for easy and quick comparisons
 * String - to store states in hash map/hash set
 */
public class F321713Source {

//finds the coordinates of the blank in the array 
static int blankindex2(char[] state){ 
	//Initialises the blank variable that will store the index location of the blank element in the array
	int blank = 0;
	
	//iterates through all elements in the state, and when blank character detected make the blank value that index 
	for (int i = 0; i < 9; i++) {
		if (state[i] == ' ') {
        	blank = i;
        	break;
        }
	}
	return blank;
}


/* Gives the amount of valid moves from a current state
 * represents move can be done , 0 = move can't be done in order {up,left,right,down}, 5th element is the blank index
 * 6th element is the number of valid moves */
static int[] typeofvalidmoves2(char[] state) { 
	//initialises moves variable as an array where all the moves are possible by default (represented by 1 values
	int[] moves = {1,1,1,1,0,0};
	
	//initialises the valid variable as 4, representing the current amount of valid moves 
	int valid = 4; 
	
	//sets the 5 element of the moves array to the index location of the blank character in the inputed state
	moves[4] = blankindex2(state);
	
	//the following 4 if statements go over the possible edge cases where a saw wouldn't be possible
	//no up possible 
	if (moves[4] >= 0 && moves[4] <=2) { 
		//sets the value for this move to zero in the moves array to indicate it isn't possible
		moves[0]=0;
		
		//removes one from valid count as this move isn't valid
		valid--;
	}
	
	//no left possible
	if (moves[4] == 0 || moves[4] == 3 || moves[4] == 6) {
		//sets the value for this move to zero in the moves array to indicate it isn't possible
		moves[1]=0;
		
		//removes one from valid count as this move isn't valid
		valid--;
	}
	
	//no right possible
	if (moves[4] == 2 || moves[4] == 5 || moves[4] == 8) {
		//sets the value for this move to zero in the moves array to indicate it isn't possible
		moves[2]=0;
		
		//removes one from valid count as this move isn't valid
		valid--;
	}
	
	//no down possible
	if (moves[4] >= 6) {
		//sets the value for this move to zero in the moves array to indicate it isn't possible
		moves[3]=0;
		
		//removes one from valid count as this move isn't valid
		valid--;
	}
	//sets the valid value as the last element in the array as a way of storing the number of possible moves from a given state
	moves[5] = valid;
	
	return moves;
}

//displays a state
static void display2(char[] state) { 
	//iterates through the state and outputs in a nice format 
	for (int i = 0; i < 9; i=i+3) {
		System.out.print(state[i]+" "+state[i+1]+" "+state[i+2]);
        System.out.println();
    }
	System.out.println();
}

//gives the valid moves from a current state
static char[][] validmoves2(char[] state) { 
	//initialises the moves variable by getting the moves data from the typeofvalidmoves2 function
	int[] moves = typeofvalidmoves2(state);
	
	//makes a list to store the possible arrays with the length equal to the maximum amount of possible moves 
	char[][] possiblemoves = new char[(moves[5])+1][9]; 
	
	//gets the blank and valid information from the moves array to know where the blank is in the inputed state and how many valid moves there are 
	int blank = moves[4];
	int index = moves[5];
	
	//sets the first state in the array possiblemoves as the current/inputed state to know what state the move has been generated from - used later on for backtracking
	possiblemoves[0] = state;
	
	/*for each of the 4 edge cases, it will generate a valid state if this state can be generated within the bounds of the 3x3 array
	 * this generated array is then added to an array that stores all possible moves from a current inputed state*/
	//if up possible 
	if (moves[0] == 1) { 
		//creates a new state array for this move 
		char[] possible = new char [9];
		
		//creates a deep copy of the initial state to stop and changes altering the inputed state
		possible = state.clone();
		
		//sets the placeholder variable as the character that is in the space where the blank character is moving to 
		char placeholder = state[blank-3];
		
		//moves the blank to the appropriate location in the state 
		possible[blank-3] = ' ';
		
		//sets the initial blank location to the placeholder - completing the swap
		possible[blank] = placeholder;
		
		//adds the new state to the possiblemoves array
		possiblemoves[index] = possible;
		
		//increments the index variable so the next state is added to a different part of the possiblemoves array
		index--;
	}
	
	//if left possible 
	if (moves[1] == 1) {
		//creates a new state array for this move 
		char[] possible = new char [9];
		
		//creates a deep copy of the initial state to stop and changes altering the inputed state
		possible = state.clone();
		
		//sets the placeholder variable as the character that is in the space where the blank character is moving to 
		char placeholder = state[blank-1];
		
		//moves the blank to the appropriate location in the state 
		possible[blank-1] = ' ';
		
		//sets the initial blank location to the placeholder - completing the swap
		possible[blank] = placeholder;
		
		//adds the new state to the possiblemoves array
		possiblemoves[index] = possible;
		
		//increments the index variable so the next state is added to a different part of the possiblemoves array
		index--;
	}
	
	//if right possible 
	if (moves[2] == 1) {
		//creates a new state array for this move 
		char[] possible = new char [9];
		
		//creates a deep copy of the initial state to stop and changes altering the inputed state
		possible = state.clone();
		
		//sets the placeholder variable as the character that is in the space where the blank character is moving to 
		char placeholder = state[blank+1];
		
		//moves the blank to the appropriate location in the state 
		possible[blank+1] = ' ';
		
		//sets the initial blank location to the placeholder - completing the swap
		possible[blank] = placeholder;
		
		//adds the new state to the possiblemoves array
		possiblemoves[index] = possible;
		
		//increments the index variable so the next state is added to a different part of the possiblemoves array
		index--;
	}
	
	//if down possible 
	if (moves[3] == 1) { 
		//creates a new state array for this move 
		char[] possible = new char [9];
		
		//creates a deep copy of the initial state to stop and changes altering the inputed state
		possible = state.clone();
		
		//sets the placeholder variable as the character that is in the space where the blank character is moving to 
		char placeholder = state[blank+3];
		
		//moves the blank to the appropriate location in the state 
		possible[blank+3] = ' ';
		
		//sets the initial blank location to the placeholder - completing the swap
		possible[blank] = placeholder;
		
		//adds the new state to the possiblemoves array
		possiblemoves[index] = possible;
		
		//increments the index variable so the next state is added to a different part of the possiblemoves array
		index--;
	} 
	//returns the array if 3x3 states that can be generated in one move from the inputed state
	return possiblemoves;	
}

	// Converts a 2D char array to a string to use as a key in the HashMap
	static String stateToString2(char[] state) {
	    StringBuilder sb = new StringBuilder();
	    for (int i = 0; i < 9; i++) {
	    	sb.append(state[i]);
	    }
	    return sb.toString();
	}
	
	//uses hash map functionality to check if a given state is contained within a hashmap
	static boolean StateSeen2(char[] possiblestate,HashMap<String, Integer> seenStates2) {
	    String stateString = stateToString2(possiblestate); // Get the string representation of the state
	    return (seenStates2.containsKey(stateString));
	}

//-------------------------------------------------------------------------
//depth first search that outputs all states reachable from a given state in one or more moves 
	static char[][] depthfirstsearch2(char[]initialstate){ 
		//initialises index variable that will be used when adding states to the hash map
		int index = 0;
		
		//creates array list to store all the generated states
		ArrayList<char[]> genstates = new ArrayList<>();
		
		//creates a stack that is used to store the pipeline of states generated, used for backtracking
		Stack<char[][]> backtracking = new Stack<>();
		
		//creates a hash map for easy checking if a state has been visited 
		HashMap<String, Integer> seenStates2 = new HashMap<>();

		//adds the initial state given by the user
		genstates.add(initialstate);
		
		//initialises currentstate variable
		char[] currentstate = new char [9];
		
		//creates a deep copy of the initial state to stop and changes altering the inputed state
		currentstate = initialstate.clone(); 
		
		// Add state to hash map
		seenStates2.put(stateToString2(initialstate), index); 
		
		//adds list of state and its valid move states  to top of stack
		backtracking.push(validmoves2(currentstate));
		index++;
		
		//while loop to ensure all states found
		while (!backtracking.isEmpty()) {
			//Initialises variable posmoves as the list of states that is at the top of the stack
			char[][] posmoves = backtracking.peek();
			
			//Initialises validstate variable to store a valid move state that hasn't been seen before/isn't in the hash map of generated states
			char[] validstate = null;
			
			//initialises size variable as the amount of states in the list posmoves 
			int size = posmoves.length;
			
			//Initialises the allseen variable as 0, this is used to keep track if a states valid moves have all been added to the hash map before
			int allseen = 0;
			
			//iterates through the posmoves array, ignoring the first element as that is the current state that will already be present in the hash map
			for (int i = 1;i<size;i++) {
				if (StateSeen2(posmoves[i],seenStates2) == true) {
					//adds to the allseen variable if the move state has already been generated/is in the hash map of generated states
					allseen++;
				}else {
					//sets the validstate variable to the move in posmoves that hasn't before been seen 
					validstate = posmoves[i];
				}
			}
			
			//if all the moves for a possible state have been generated/seen before we need to backtrack to the previous state (by the logic of a dfs)
			if (allseen == posmoves.length-1){
				//pops the current state from backtrack
				backtracking.pop();
				
				//begins the loop again now that a backtrack has occurred 
				continue;
				
			//if there is a move state that hasn't before been generated, we need to add this to the stack and the hash map of seen states
			} else {
				// Add state to hash map
				seenStates2.put(stateToString2(validstate),index);
				
				//adds move state to list
				genstates.add(validstate);
				
				//adds move state to stack along with the set of possible moves from this new state
				backtracking.push(validmoves2(validstate));
				
				//increments the index
				index++;
			}
		}
		//creates an array with dimensions the same as the array list 
		char[][] allstates = new char[genstates.size()][9];
		
		//takes all the elements in the array list and puts them into the char[][] array
		allstates = genstates.toArray(allstates);
		return allstates;
	}
//-------------------------------------------------------------------------
	static char[] getuserstate(Scanner userin) {
	    char[] S1;
	    while (true){
		    System.out.println("Enter the start state with a space representing the blank (e.g. - a,b,c,d,e,f, ,g,h or abcedf gh):");
		    System.out.println("");
		    
		    //takes user input
		    String inputstate = userin.nextLine();
		    // removes commas (if contains any)
		    inputstate = inputstate.replace(",", "");
		    
		    // makes into data type char[]
		    S1 = inputstate.toCharArray();
		    
		    // need to add checks to make sure it is the same format and contains only one blank etc
		    if (S1.length < 9) {
		    	System.out.println("You have not entered the correct amount of characters");
		    	continue;
		    }
		    System.out.println("the state you inputted is:");
		    display2(S1);
		    System.out.println("Do you want re-enter this state? (Y/N)");
		    String YorN = userin.nextLine().toUpperCase();
		    if (YorN.equals("N")) {
		    	break;
		    }else {
		    	System.out.println(YorN);
		    	continue;
		    }
	    }
	    return S1;
	}
	
	//writes to file
	static void fileformat(char[][] states, FileWriter filewriter) {  
		try {
			for (int j = 0; j < states.length;j++) {
				for (int i = 0; i < 9; i=i+3) {
					filewriter.write(states[j][i]+" "+states[j][i+1]+" "+states[j][i+2]);
					filewriter.write("\n");
			    	}
				filewriter.write("\n");
				}
			}
		catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}
	
	//writes to file
	static void write2file(char[][] statestowrite,String filename) { 
		try {
	        FileWriter filewriter = new FileWriter(filename);
	        fileformat(statestowrite,filewriter);
	        filewriter.close();
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
	
	//finds the intersection of two arrays
	static char[][] intersection(char[][] S1, char[][] S2){ 
		//initialises hash set for easy evaluating if a state is present in a list
		HashSet<String> set2 = new HashSet<>();
		
		//an array list to add the states that are in the intersection 
		ArrayList<char[]> intersections = new ArrayList<char[]>();

		//fills the hash set with the elements from one of the two inputed sets of states
		for (int i = 0; i<S2.length;i++) {
			set2.add(stateToString2(S2[i]));
		}
		
		//iterated through the other set of states to see if the elements are present in the hash set of the other set of states 
		for (int i = 0; i<S1.length;i++) {
			if (set2.contains(stateToString2(S1[i]))) {
				//if the element is present in the hash set then it is present in both so add to the intersections array list 
				intersections.add(S1[i]);
			}
		}
		
		//if there are no elements in the intersection of the two sets it will output null
		if (intersections.size()==0) {
			return null;
		}else {
			//if there are elements in the intersection then it will transform the array list into an array of length equal to the length of the arraylist
			char[][] intersection = new char [intersections.size()][9];
			for (int i = 0;i<intersections.size();i++) {
				intersection[i] = intersections.get(i);
			}
			return intersection;
		}
	}
	
	static void makefile(String filename) {
		try {
            File myFile = new File(filename);
            if (myFile.createNewFile()) {
                System.out.println("File created: " + myFile.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
	}
		
	public static void main(String[] args) {
		//main code that gives outputs for the user to read and calls the appropriate functions
		makefile("Q4ii-A.txt");
		makefile("Q4ii-C.txt");
		makefile("Q4ii-E.txtab");
		Scanner userin = new Scanner(System.in);
	    char[] S1 = getuserstate(userin);
	    char[][] GenS1 = depthfirstsearch2(S1);
	    write2file(GenS1,"Q4ii-A.txt");
	    System.out.println("");
	    char[] S2 = getuserstate(userin);
	    userin.close();
	    char[][] GenS2 = depthfirstsearch2(S2);
	    write2file(GenS2,"Q4ii-C.txt");
	    char[][] intersection = intersection(GenS1,GenS2);
	    int modintersection=0;
	    if (intersection!=null) {
	    	modintersection = intersection.length;
		    write2file(intersection,"Q4ii-E.txt");
	    }
	    else {
	    	System.out.println("there are no common states and so the text file Q4ii-E.txt will remain empty");
	    	try {
		        FileWriter filewriter = new FileWriter("Q4ii-E.txt");
		        filewriter.write("");
		        filewriter.close();
		    } catch (IOException e) {
		        e.printStackTrace();
		    }
	    }
	    //final outputs of the code as asked for in question 4(ii)
	    System.out.println("");
	    System.out.println("A.  R(S1)  - all states are written in  Q4ii-A.txt");
	    System.out.println("B. |R(S1)| = "+GenS1.length);
	    System.out.println("C.  R(S2)  - all states are written in  Q4ii-C.txt");
	    System.out.println("D. |R(S2)| = "+GenS2.length);
	    System.out.println("E.  R(S1) ∩ R(S2)  - all states are written in  Q4ii-E.txt (if any states)");
	    System.out.println("F. |R(S1) ∩ R(S2)| = "+modintersection);
	}
}