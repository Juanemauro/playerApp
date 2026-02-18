import { Show, SimpleShowLayout, TextField } from "react-admin";
import PlayerTitle from "./PlayerTitle";

const PlayerShow = () => {
    return (
        <Show title={<PlayerTitle />}>
            <SimpleShowLayout>
                <TextField source="firstName" />
                <TextField source="lastName" />
                <TextField source="jerseyNumber" />
                <TextField source="country" />
            </SimpleShowLayout>           
        </Show>
    );
};

export default PlayerShow;