import { Create, SimpleForm, TextInput, NumberInput } from "react-admin";

const TeamCreate = () => (
    <Create actions>
        <SimpleForm>
            <TextInput source="name" />
            <NumberInput source="foundationYear" />
            <TextInput source="country" />
        </SimpleForm>
    </Create>
);

export default TeamCreate