// default package

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt8 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ zt8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                View view = (View) obj;
                RectF rectF = ProfileActivity.Z6;
                if (view instanceof hqb) {
                    hqb hqbVar = (hqb) view;
                    hqbVar.a.setLoading(profileActivity.o5);
                    hqbVar.b.setLoading(profileActivity.o5);
                    break;
                }
                break;
            case 1:
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.w2((Boolean) obj);
                break;
            case 2:
                View view2 = (View) obj;
                RectF rectF3 = ProfileActivity.Z6;
                if (view2 instanceof li5) {
                    ((li5) view2).setTextColor(etb.v0(etb.L6, profileActivity.A0));
                } else if (view2 instanceof hqb) {
                    ((hqb) view2).updateColors();
                } else if (view2 instanceof xpb) {
                    ((xpb) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof at7) {
                    ((at7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof ez8) {
                    ez8 ez8Var = (ez8) view2;
                    gk2 gk2Var = ez8Var.r;
                    int M = gl.M(8.0f);
                    int i = etb.o6;
                    atb atbVar = ez8Var.a;
                    int p1 = etb.p1(0.1f, etb.v0(i, atbVar));
                    int p12 = etb.p1(0.22f, etb.v0(i, atbVar));
                    gk2Var.setBackground(etb.i0(M, M, M, M, p1, p12, p12));
                    gk2Var.setTextColor(etb.v0(i, atbVar));
                } else if (view2 instanceof nx8) {
                    ((nx8) view2).updateColors();
                }
                pw8 pw8Var = profileActivity.d;
                profileActivity.a.getClass();
                pw8Var.d(RecyclerView.S(view2));
                profileActivity.d.getClass();
                break;
            default:
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new tz3(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                break;
        }
    }
}
