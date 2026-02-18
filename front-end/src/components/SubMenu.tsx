import { ReactNode } from 'react';
import { List, ListItemButton, ListItemIcon, ListItemText, Collapse } from '@mui/material';
import ExpandMore from '@mui/icons-material/ExpandMore';

interface SubMenuProps {
    handleToggle: () => void;
    isOpen: boolean;
    name: string;
    icon: ReactNode;
    children: ReactNode;
    dense?: boolean;
}

const SubMenu = ({ handleToggle, isOpen, name, icon, children, dense = false }: SubMenuProps) => {

    const header = (
        // handleToggle se define en el padre y se recibe por props
        // dense espaciado vertical compacto
        <ListItemButton dense={dense} onClick={handleToggle}>
            <ListItemIcon sx={{ minWidth: 40 }}>
                {icon}
            </ListItemIcon>
            <ListItemText primary={name} />
            {/* ^ icon animado para expandir/colapsar */}
            {isOpen ? <ExpandMore sx={{ transform: 'rotate(180deg)' }} /> : <ExpandMore />}
        </ListItemButton>
    );

    return (
        <>
            {header}
            {/* animación al clickear */}
            <Collapse in={isOpen} timeout="auto" unmountOnExit>
                <List
                    component="div"
                    disablePadding
                    sx={{
                        '& .MuiListItemButton-root': {
                            pl: 2,
                        },
                    }}
                >
                    {children}
                </List>
            </Collapse>
        </>
    );
};

export default SubMenu;
