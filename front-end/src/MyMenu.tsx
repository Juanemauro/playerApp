import { Menu, useGetList, useStore } from 'react-admin';
import SubMenu from './components/SubMenu';
import FormatListBulletedIcon from '@mui/icons-material/FormatListBulleted';
import GroupWorkIcon from '@mui/icons-material/GroupWork'; 



export const MyMenu = () => {
    // hook personalizado para manejar el estado del submenú de ligas
    const [openLeagues, setOpenLeagues] = useStore('leagues.menu.open', false);
    // hook de react-admin para obtener la lista de ligas
    const { data: leagues, isLoading } = useGetList('leagues', {
        pagination: { page: 1, perPage: 100 },
        sort: { field: 'name', order: 'ASC' },
    });

    const handleToggle = () => {
        setOpenLeagues(!openLeagues);
    };

    return (
        <Menu>
            {/* menú Dashboard por defecto -> presentación */}
            {/* <Menu.DashboardItem /> */}
            <Menu.ResourceItem name="players" />
            <Menu.ResourceItem name="teams" />
            
            <SubMenu
                handleToggle={handleToggle}
                isOpen={openLeagues}
                name="Leagues"

                icon={<GroupWorkIcon />}
            >
                <Menu.ResourceItem 
                    name="leagues" 
                    primaryText="All Leagues" 
                    sx={{ pl: 3 }}
                />
                
                {!isLoading && leagues && leagues.map(league => (
                    <Menu.Item
                        key={league.id}
                        to={`/leagues/${league.id}/show`}
                        primaryText={league.name}
                        leftIcon={<FormatListBulletedIcon />} 
                        sx={{ pl: 3 }}
                    />
                ))}
            </SubMenu>
        </Menu>
    );
};
