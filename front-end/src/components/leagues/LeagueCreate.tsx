import { Create, NumberInput, SimpleForm, TextInput } from "react-admin"


const LeagueCreate = () => {
    return (
        <Create>
            <SimpleForm>               
                <TextInput source="name" required />
                <TextInput source="country" required />
                <NumberInput source="foundationYear" required />
                <NumberInput source="categoryCount" required />
                <NumberInput source="teamCount" required />
            </SimpleForm>
        </Create>
    );
};

export default LeagueCreate;