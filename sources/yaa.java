// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yaa implements do9, fo9, tp3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ yaa(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // tp3
    public final boolean I() {
        return false;
    }

    @Override // do9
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
        if (((aba) arrayList.get(i)).a != 1) {
            if (((aba) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((aba) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((aba) arrayList.get(i)).a == 4) {
                df dfVar = dl.L(saveToGallerySettingsActivity.getParentActivity(), qo6.M0(2131747478, null), qo6.M0(2131747479, null), qo6.M0(2131751521, null), new ay9(saveToGallerySettingsActivity, (byte) 16), null).a;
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
        zp3 zp3Var = new zp3(bundle2);
        zp3Var.H2 = new yaa(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(zp3Var);
    }

    @Override // tp3
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((zs7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // do9
    public final boolean u(View view) {
        return false;
    }

    @Override // tp3
    public final boolean w(zp3 zp3Var) {
        return false;
    }

    @Override // fo9
    public final void g() {
    }

    @Override // fo9
    public final void j(float f) {
    }

    @Override // do9
    public final void q(View view, float f, float f2) {
    }

    @Override // fo9
    public final boolean d(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((aba) arrayList.get(i)).a != 2) {
            return false;
        }
        cba cbaVar = ((aba) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, qo6.M0(2131751203, null), false, null);
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, qo6.M0(2131751465, null), false, null);
        int i2 = ord.j7;
        c2.d(ord.v0(null, i2, false), ord.v0(null, i2, false));
        o8 N = dl.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new vf((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new l75(saveToGallerySettingsActivity, N, cbaVar, (byte) 19));
        return true;
    }
}
