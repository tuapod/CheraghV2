package ir.cheragh.v2.ui.mobile.main.component

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import ir.cheragh.v2.R
import ir.cheragh.v2.ui.mobile.compose.AppTopBar
import ir.cheragh.v2.ui.mobile.main.MainAction

/**
 * CheraghV2: minimal top bar.
 *
 * The drawer (hamburger), search and more (three-dot) menus are removed:
 * the app is fully backend-managed and offers no manual configuration
 * entry points. Only the "refresh servers from backend" action remains.
 */
@Composable
fun MainTopBar(
    isLoading: Boolean,
    onAction: (MainAction) -> Unit
) {
    AppTopBar(
        title = stringResource(R.string.app_name),
        onBackClick = {},
        isLoading = isLoading,
        actions = {
            IconButton(onClick = { onAction(MainAction.UpdateSubscriptions) }) {
                Icon(
                    painterResource(R.drawable.ic_refresh_24dp),
                    contentDescription = stringResource(R.string.title_sub_update)
                )
            }
        }
    )
}
