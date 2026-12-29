// default package

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class v5f implements qg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v5f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qg9
    public final void f(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((TwoStepVerificationActivity) obj).s0(i);
                break;
            case 1:
                ((WallpapersListActivity) obj).L0(i);
                break;
            default:
                pxf pxfVar = (pxf) obj;
                String M0 = fj6.M0(2131753692, null);
                StringBuilder l = h50.l(M0, " ");
                String[] strArr = WallpapersListActivity.n0;
                l.append(fj6.M0(WallpapersListActivity.o0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(yle.v0(null, yle.v8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = pxfVar.I;
                wallpapersListActivity.N.setSearchFieldCaption(spannableString);
                wallpapersListActivity.N.setSearchFieldHint(null);
                wallpapersListActivity.N.Q("", true);
                pxfVar.n = strArr[i];
                pxfVar.E("", true);
                break;
        }
    }
}
