
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class ModelRunner(model) {

    //get text of question node of JSON from written documetn
fileReader fr = new fileReader;

int batchSize = 50; /how many passed in at a time
int progress

read output\questions.json
for each Question in questions
progress 

if quesitonText = Blank
get questionText node and add it to 
texts[];

get questionID node and add it to 
questionIDs[]; //this will remain in the correct order for later comparison 

float[][] vectors = Embedder.embed(model, texts, batchSize);
     


    }