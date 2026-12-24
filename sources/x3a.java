// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x3a implements qh9, sh9, im3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ x3a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // im3
    public final boolean H() {
        return false;
    }

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            saveToGallerySettingsActivity.c0().a = !r9.a;
            saveToGallerySettingsActivity.d0();
            saveToGallerySettingsActivity.e0();
            return;
        }
        if (i == saveToGallerySettingsActivity.f) {
            saveToGallerySettingsActivity.c0().b = !r9.b;
            saveToGallerySettingsActivity.d0();
            saveToGallerySettingsActivity.e0();
            return;
        }
        if (((z3a) arrayList.get(i)).a != 1) {
            if (((z3a) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((z3a) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((z3a) arrayList.get(i)).a == 4) {
                de deVar = dk.L(saveToGallerySettingsActivity.getParentActivity(), wi6.M0(2131747506, null), wi6.M0(2131747507, null), wi6.M0(2131751554, null), new gx9(saveToGallerySettingsActivity, (byte) 9), null).a;
                deVar.show();
                deVar.i();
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
        om3 om3Var = new om3(bundle2);
        om3Var.E2 = new x3a(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(om3Var);
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((dn7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // im3
    public final boolean t(om3 om3Var) {
        return false;
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    @Override // sh9
    public final void g() {
    }

    @Override // sh9
    public final void m(float f) {
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }

    @Override // sh9
    public final boolean f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((z3a) arrayList.get(i)).a != 2) {
            return false;
        }
        b4a b4aVar = ((z3a) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, wi6.M0(2131751236, null), false, null);
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, wi6.M0(2131751498, null), false, null);
        int i2 = p0c.j7;
        c2.d(p0c.v0(null, i2, false), p0c.v0(null, i2, false));
        o8 N = dk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new ue((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new p25(saveToGallerySettingsActivity, N, b4aVar, (byte) 19));
        return true;
    }
}
