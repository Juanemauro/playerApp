import { SimpleForm, TextInput, NumberInput, Edit } from "react-admin";
import PlayerTitle from "./LeagueTitle";

const PlayerEdit = () => {
    return (
        <Edit title={<PlayerTitle />}>
            <SimpleForm>               
                <TextInput source="name" required/>
                <TextInput source="country" required />
                <NumberInput source="foundationYear" required />                
                <NumberInput source="teamCount" required />
                <NumberInput source="categoryCount" required />
            </SimpleForm>
        </Edit>
    );
};

export default PlayerEdit;