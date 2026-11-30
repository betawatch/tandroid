// default package

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xyc implements z89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xyc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // z89
    public final void e(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yyc yycVar = (yyc) obj;
                String M0 = sc6.M0(2131753723, null);
                StringBuilder l = b00.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(sc6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(pqb.w0(null, pqb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = yycVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                yycVar.n = strArr[i];
                yycVar.E("", true);
                break;
            default:
                vh4 vh4Var = (vh4) obj;
                if (!(view instanceof mha)) {
                    if (!(view instanceof pha)) {
                        if (!(view instanceof iha)) {
                            if (!(view instanceof ex2)) {
                                if (view instanceof xf3) {
                                    vh4Var.e(i, view, ((xf3) view).getMessage(), 0);
                                    break;
                                }
                            } else {
                                vh4Var.e(i, view, ((ex2) view).getMessageObject(), 0);
                                break;
                            }
                        } else {
                            vh4Var.e(i, view, ((iha) view).getMessage(), 0);
                            break;
                        }
                    } else {
                        vh4Var.e(i, view, ((pha) view).getMessage(), 0);
                        break;
                    }
                } else {
                    vh4Var.e(i, view, ((mha) view).getMessage(), 0);
                    break;
                }
                break;
        }
    }
}
