// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wq1 extends n97 {
    public final /* synthetic */ gw1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq1(gw1 gw1Var, Context context, int i, xa7 xa7Var) {
        super(context);
        this.f = gw1Var;
        this.a = null;
        if (!xa7Var.i4()) {
            xa7Var.R4();
        }
        oo4 oo4Var = new oo4(context, null);
        this.c = oo4Var;
        oo4Var.e(vxb.A8, vxb.c6, -1);
        oo4Var.setViewType(13);
        oo4Var.setIsSingleCell(false);
        addView(oo4Var, x2f.c(-1.0f, -2));
        dd6 dd6Var = new dd6(context, null);
        this.b = dd6Var;
        dd6Var.setTextSize(1, 14.0f);
        dd6Var.setGravity(19);
        xyb.X(dd6Var, vxb.y8, null);
        xyb.G(dd6Var, vxb.Rc, null);
        dd6Var.setEllipsize(TextUtils.TruncateAt.END);
        dd6Var.setSingleLine();
        dd6Var.setLines(1);
        dd6Var.setMaxLines(1);
        addView(dd6Var, x2f.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = ij7.s1(i).h1(-xa7.B0(xa7Var.k));
        tL_channels_getMessageAuthor.id = xa7Var.f1();
        dd6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new o32(this, i, (byte) 3));
        setBackground(vxb.V(vxb.v0(null, vxb.C5, false), 6, 0));
        setEnabled(false);
    }
}
