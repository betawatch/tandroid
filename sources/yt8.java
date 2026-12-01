// default package

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt8 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;

    public /* synthetic */ yt8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                View view = (View) obj;
                RectF rectF = ProfileActivity.Z6;
                if (view instanceof fqb) {
                    fqb fqbVar = (fqb) view;
                    fqbVar.a.setLoading(profileActivity.o5);
                    fqbVar.b.setLoading(profileActivity.o5);
                    break;
                }
                break;
            case 1:
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.v2((Boolean) obj);
                break;
            case 2:
                View view2 = (View) obj;
                RectF rectF3 = ProfileActivity.Z6;
                if (view2 instanceof mi5) {
                    ((mi5) view2).setTextColor(ctb.v0(ctb.L6, profileActivity.A0));
                } else if (view2 instanceof fqb) {
                    ((fqb) view2).updateColors();
                } else if (view2 instanceof vpb) {
                    ((vpb) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof zs7) {
                    ((zs7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof dz8) {
                    dz8 dz8Var = (dz8) view2;
                    gk2 gk2Var = dz8Var.r;
                    int M = gl.M(8.0f);
                    int i = ctb.o6;
                    ysb ysbVar = dz8Var.a;
                    int p1 = ctb.p1(0.1f, ctb.v0(i, ysbVar));
                    int p12 = ctb.p1(0.22f, ctb.v0(i, ysbVar));
                    gk2Var.setBackground(ctb.i0(M, M, M, M, p1, p12, p12));
                    gk2Var.setTextColor(ctb.v0(i, ysbVar));
                } else if (view2 instanceof mx8) {
                    ((mx8) view2).updateColors();
                }
                ow8 ow8Var = profileActivity.d;
                profileActivity.a.getClass();
                ow8Var.d(RecyclerView.S(view2));
                profileActivity.d.getClass();
                break;
            default:
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new uz3(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                break;
        }
    }
}
