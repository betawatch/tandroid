// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z9a implements en9, gn9, sp3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ z9a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // sp3
    public final boolean I() {
        return false;
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            saveToGallerySettingsActivity.k0().a = !r9.a;
            saveToGallerySettingsActivity.l0();
            saveToGallerySettingsActivity.m0();
            return;
        }
        if (i == saveToGallerySettingsActivity.f) {
            saveToGallerySettingsActivity.k0().b = !r9.b;
            saveToGallerySettingsActivity.l0();
            saveToGallerySettingsActivity.m0();
            return;
        }
        if (((baa) arrayList.get(i)).a != 1) {
            if (((baa) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((baa) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((baa) arrayList.get(i)).a == 4) {
                df dfVar = dl.L(saveToGallerySettingsActivity.getParentActivity(), oo6.M0(2131747478, null), oo6.M0(2131747479, null), oo6.M0(2131751521, null), new bx9(saveToGallerySettingsActivity, (byte) 16), null).a;
                dfVar.show();
                dfVar.i();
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
        yp3 yp3Var = new yp3(bundle2);
        yp3Var.H2 = new z9a(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(yp3Var);
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((ls7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        return false;
    }

    @Override // gn9
    public final void g() {
    }

    @Override // gn9
    public final void j(float f) {
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }

    @Override // gn9
    public final boolean d(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((baa) arrayList.get(i)).a != 2) {
            return false;
        }
        daa daaVar = ((baa) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, oo6.M0(2131751203, null), false, null);
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, oo6.M0(2131751465, null), false, null);
        int i2 = fqd.j7;
        c2.d(fqd.v0(null, i2, false), fqd.v0(null, i2, false));
        o8 N = dl.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new vf((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new k75(saveToGallerySettingsActivity, N, daaVar, (byte) 19));
        return true;
    }
}
