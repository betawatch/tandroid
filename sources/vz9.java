// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz9 implements id9, kd9, ll3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ vz9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // ll3
    public final boolean F() {
        return false;
    }

    @Override // id9
    public final boolean e0(View view) {
        return false;
    }

    @Override // id9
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
        if (((xz9) arrayList.get(i)).a != 1) {
            if (((xz9) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((xz9) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((xz9) arrayList.get(i)).a == 4) {
                qd qdVar = rj.L(saveToGallerySettingsActivity.getParentActivity(), ag6.M0(2131747587, null), ag6.M0(2131747588, null), ag6.M0(2131751555, null), new ax9(saveToGallerySettingsActivity, (byte) 2), null).a;
                qdVar.show();
                qdVar.h();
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
        rl3 rl3Var = new rl3(bundle2);
        rl3Var.E2 = new vz9(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(rl3Var);
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((zj7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    @Override // kd9
    public final void k() {
    }

    @Override // kd9
    public final void l(float f) {
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
    }

    @Override // kd9
    public final boolean f(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((xz9) arrayList.get(i)).a != 2) {
            return false;
        }
        zz9 zz9Var = ((xz9) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        b8 c = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, ag6.M0(2131751237, null), false, null);
        b8 c2 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, ag6.M0(2131751499, null), false, null);
        int i2 = lvb.p7;
        c2.d(lvb.w0(null, i2, false), lvb.w0(null, i2, false));
        n8 N = rj.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new ie((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new d05(saveToGallerySettingsActivity, N, zz9Var, (byte) 19));
        return true;
    }
}
