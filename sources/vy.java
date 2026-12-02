// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vy(fg7 fg7Var, long j, aq0 aq0Var) {
        this.a = (byte) 4;
        this.c = fg7Var;
        this.b = j;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                fz fzVar = (fz) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = fzVar.b2;
                fzVar.R1.setLoading(false);
                fzVar.q2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    d31 d31Var = new d31(fzVar.getContext(), fzVar.H0);
                    d31Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = ue6.M0(z ? 2131750260 : 2131750259, null);
                    TextView textView = d31Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(gl.o());
                    String a0 = ue6.a0(null, null, 2131750295, Integer.valueOf(fzVar.c2.d.gifts_per_round));
                    TextView textView2 = d31Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    fzVar.X0();
                    h31.f(frameLayout, d31Var, 2750).j();
                    j2b.v(fzVar.a, false).n(null, false, true);
                }
                if (str != null) {
                    fzVar.X0();
                    new p31(frameLayout, fzVar.H0).Q(R.raw.error, 36, ue6.a0(null, null, 2131743520, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    jq2.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                    p31.b0(eVar).g0(tL_error, false);
                    break;
                } else {
                    jq2.d(2, -j, eVar);
                    break;
                }
            case 2:
                cy4 cy4Var = (cy4) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                LongSparseArray longSparseArray = cy4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    cy4Var.getMessagesController().j4(tL_StarGiftAuctionState.users, false);
                    cy4Var.getMessagesController().c4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        cy4Var.j(j2, new v9c((Object) cy4Var, j2, (TLObject) tL_StarGiftAuctionState, (byte) 3));
                        break;
                    } else {
                        cy4Var.f(j2, tL_StarGiftAuctionState);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.C1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    gl.d3(new xf2((Object) launchActivity, (Object) l, this.b, (byte) 26));
                    break;
                }
                break;
            default:
                fg7 fg7Var = (fg7) obj3;
                if (((TLRPC.Bool) obj) != null) {
                    fg7Var.e3(0, j, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vy(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
