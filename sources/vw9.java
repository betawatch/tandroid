// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vw9 implements ga9, ia9, ak3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ vw9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // ak3
    public final boolean E() {
        return false;
    }

    @Override // ga9
    public final void h(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            saveToGallerySettingsActivity.b0().a = !r9.a;
            saveToGallerySettingsActivity.c0();
            saveToGallerySettingsActivity.d0();
            return;
        }
        if (i == saveToGallerySettingsActivity.f) {
            saveToGallerySettingsActivity.b0().b = !r9.b;
            saveToGallerySettingsActivity.c0();
            saveToGallerySettingsActivity.d0();
            return;
        }
        if (((xw9) arrayList.get(i)).a != 1) {
            if (((xw9) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((xw9) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((xw9) arrayList.get(i)).a == 4) {
                id idVar = jj.L(saveToGallerySettingsActivity.getParentActivity(), xd6.M0(2131747632, null), xd6.M0(2131747633, null), xd6.M0(2131751555, null), new j99(saveToGallerySettingsActivity, (byte) 24), null).a;
                idVar.show();
                idVar.h();
                return;
            }
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("onlySelect", true);
        bundle2.putBoolean("checkCanWrite", false);
        int i2 = saveToGallerySettingsActivity.a;
        if (i2 == 2) {
            bundle2.putInt("dialogsType", 6);
        } else if (i2 == 4) {
            bundle2.putInt("dialogsType", 5);
        } else {
            bundle2.putInt("dialogsType", 4);
        }
        bundle2.putBoolean("allowGlobalSearch", false);
        gk3 gk3Var = new gk3(bundle2);
        gk3Var.E2 = new vw9(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(gk3Var);
    }

    @Override // ak3
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((th7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // ga9
    public final boolean r(View view) {
        return false;
    }

    @Override // ak3
    public final boolean s(gk3 gk3Var) {
        return false;
    }

    @Override // ia9
    public final void g() {
    }

    @Override // ia9
    public final void i(float f) {
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
    }

    @Override // ia9
    public final boolean h(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((xw9) arrayList.get(i)).a != 2) {
            return false;
        }
        zw9 zw9Var = ((xw9) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, xd6.M0(2131751237, null), false, null);
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, xd6.M0(2131751499, null), false, null);
        int i2 = xrb.p7;
        c2.d(xrb.w0(null, i2, false), xrb.w0(null, i2, false));
        m8 N = jj.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new ae((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new dy4(saveToGallerySettingsActivity, N, zw9Var, (byte) 19));
        return true;
    }
}
