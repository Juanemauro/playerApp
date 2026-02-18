import { Edit, SimpleForm, TextInput, NumberInput } from "react-admin";
import { TeamTitle } from "./TeamTitle";


const TeamEdit = () => (
    <Edit title={<TeamTitle />}>
        <SimpleForm>
            <TextInput source="name" />
            <NumberInput source="foundationYear" />
            <TextInput source="country" />
        </SimpleForm>
    </Edit>
);

export default TeamEdit;