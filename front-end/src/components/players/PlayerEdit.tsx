import { SimpleForm, TextInput, NumberInput, ReferenceInput, SelectInput, Edit } from "react-admin";
import PlayerTitle from "./PlayerTitle";

const PlayerEdit = () => {
    return (
        <Edit title={<PlayerTitle />}>
            <SimpleForm>               
                <TextInput source="firstName" required/>
                <TextInput source="lastName" required/>
                <NumberInput source="jerseyNumber" required />
                <TextInput source="country" required />
                <ReferenceInput source="teamId" reference="teams">
                    <SelectInput optionText="name" required />
                </ReferenceInput>
            </SimpleForm>
        </Edit>
    );
};

export default PlayerEdit;