import { Create, NumberInput, ReferenceInput, SelectInput, SimpleForm, TextInput } from "react-admin"


const PlayerCreate = () => {
    return (
        <Create>
            <SimpleForm>               
                <TextInput source="firstName" required />
                <TextInput source="lastName" required />
                <NumberInput source="jerseyNumber" required />
                <TextInput source="country" required />
                <ReferenceInput source="teamId" reference="teams">
                    <SelectInput optionText="name" />
                </ReferenceInput>
            </SimpleForm>
        </Create>
    );
};

export default PlayerCreate;