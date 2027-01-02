// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws9 implements p79, r79, xj3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ ws9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // xj3
    public final boolean I() {
        return false;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            saveToGallerySettingsActivity.i0().a = !r9.a;
            saveToGallerySettingsActivity.j0();
            saveToGallerySettingsActivity.k0();
            return;
        }
        if (i == saveToGallerySettingsActivity.f) {
            saveToGallerySettingsActivity.i0().b = !r9.b;
            saveToGallerySettingsActivity.j0();
            saveToGallerySettingsActivity.k0();
            return;
        }
        if (((xs9) arrayList.get(i)).a != 1) {
            if (((xs9) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((xs9) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((xs9) arrayList.get(i)).a == 4) {
                bf bfVar = sk.L(saveToGallerySettingsActivity.getParentActivity(), md6.M0(2131747445, null), md6.M0(2131747446, null), md6.M0(2131751521, null), new vf9(saveToGallerySettingsActivity, (byte) 17), null).a;
                bfVar.show();
                bfVar.i();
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
        dk3 dk3Var = new dk3(bundle2);
        dk3Var.H2 = new ws9(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(dk3Var);
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((gg7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }

    @Override // r79
    public final void h() {
    }

    @Override // r79
    public final void m(float f) {
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }

    @Override // r79
    public final boolean g(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((xs9) arrayList.get(i)).a != 2) {
            return false;
        }
        zs9 zs9Var = ((xs9) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, md6.M0(2131751203, null), false, null);
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, md6.M0(2131751465, null), false, null);
        int i2 = eve.j7;
        c2.d(eve.v0(null, i2, false), eve.v0(null, i2, false));
        o8 N = sk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new ag((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new zy4(saveToGallerySettingsActivity, N, zs9Var, (byte) 19));
        return true;
    }
}
