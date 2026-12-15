// default package

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y1a implements pf9, rf9, hm3 {
    public final /* synthetic */ SaveToGallerySettingsActivity a;

    public /* synthetic */ y1a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.a = saveToGallerySettingsActivity;
    }

    @Override // hm3
    public final boolean G() {
        return false;
    }

    @Override // pf9
    public final void g(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (i == saveToGallerySettingsActivity.e) {
            saveToGallerySettingsActivity.d0().a = !r9.a;
            saveToGallerySettingsActivity.e0();
            saveToGallerySettingsActivity.f0();
            return;
        }
        if (i == saveToGallerySettingsActivity.f) {
            saveToGallerySettingsActivity.d0().b = !r9.b;
            saveToGallerySettingsActivity.e0();
            saveToGallerySettingsActivity.f0();
            return;
        }
        if (((a2a) arrayList.get(i)).a != 1) {
            if (((a2a) arrayList.get(i)).a == 2) {
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", ((a2a) arrayList.get(i)).c.d);
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
                saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle));
                return;
            }
            if (((a2a) arrayList.get(i)).a == 4) {
                de deVar = dk.L(saveToGallerySettingsActivity.getParentActivity(), fi6.M0(2131747555, null), fi6.M0(2131747556, null), fi6.M0(2131751557, null), new fv9(saveToGallerySettingsActivity, (byte) 9), null).a;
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
        nm3 nm3Var = new nm3(bundle2);
        nm3Var.E2 = new y1a(saveToGallerySettingsActivity);
        saveToGallerySettingsActivity.presentFragment(nm3Var);
    }

    @Override // hm3
    public final boolean r(nm3 nm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, s9c s9cVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ((vl7) arrayList.get(0)).a);
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        bundle.putInt(TeXSymbolParser.TYPE_ATTR, saveToGallerySettingsActivity.a);
        saveToGallerySettingsActivity.presentFragment(new SaveToGallerySettingsActivity(bundle), true);
        return true;
    }

    @Override // hm3
    public final boolean u(nm3 nm3Var) {
        return false;
    }

    @Override // pf9
    public final boolean z(View view) {
        return false;
    }

    @Override // rf9
    public final void e() {
    }

    @Override // rf9
    public final void h(float f) {
    }

    @Override // pf9
    public final void l(View view, float f, float f2) {
    }

    @Override // rf9
    public final boolean g(float f, float f2, int i, View view) {
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.a;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        if (((a2a) arrayList.get(i)).a != 2) {
            return false;
        }
        c2a c2aVar = ((a2a) arrayList.get(i)).c;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(saveToGallerySettingsActivity.getParentActivity(), null);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, fi6.M0(2131751239, null), false, null);
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, fi6.M0(2131751501, null), false, null);
        int i2 = vxb.j7;
        c2.d(vxb.v0(null, i2, false), vxb.v0(null, i2, false));
        o8 N = dk.N(saveToGallerySettingsActivity, actionBarPopupWindow$ActionBarPopupWindowLayout, view, f, f2);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setParentWindow(N);
        c.setOnClickListener(new ue((Object) saveToGallerySettingsActivity, (Object) N, i, (byte) 14));
        c2.setOnClickListener(new rx4(saveToGallerySettingsActivity, N, c2aVar, (byte) 20));
        return true;
    }
}
