import { Show, SimpleShowLayout, TextField, NumberField } from "react-admin";
import { TeamTitle } from './TeamTitle'; // Importas el título

export const TeamShow = () => (
    <Show title={<TeamTitle />}>
        <SimpleShowLayout>
            <TextField source="id" />
            <TextField source="name" label="Equipo" />
            <NumberField source="foundationYear" label="Año de Fundación" />
            <TextField source="country" label="País" />
        </SimpleShowLayout>
    </Show>
);

export default TeamShow;