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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y00 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y00(wp7 wp7Var, long j, js0 js0Var) {
        this.a = (byte) 4;
        this.c = wp7Var;
        this.b = j;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                i10 i10Var = (i10) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = i10Var.e2;
                i10Var.U1.setLoading(false);
                i10Var.t2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    l51 l51Var = new l51(i10Var.getContext(), i10Var.K0);
                    l51Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = oo6.M0(z ? 2131750187 : 2131750186, null);
                    TextView textView = l51Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(an.o());
                    String a0 = oo6.a0(null, null, 2131750222, Integer.valueOf(i10Var.f2.d.gifts_per_round));
                    TextView textView2 = l51Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    i10Var.Y0();
                    p51.f(frameLayout, l51Var, 2750).j();
                    tfb.v(i10Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    i10Var.Y0();
                    new w51(frameLayout, i10Var.K0).Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    qt2.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                    w51.b0(eVar).g0(tL_error, false);
                    break;
                } else {
                    qt2.d(2, -j, eVar);
                    break;
                }
            case 2:
                g55 g55Var = (g55) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                LongSparseArray longSparseArray = g55Var.e;
                if (tL_StarGiftAuctionState != null) {
                    g55Var.getMessagesController().q4(tL_StarGiftAuctionState.users, false);
                    g55Var.getMessagesController().j4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        g55Var.j(j2, new n7e((Object) g55Var, j2, (TLObject) tL_StarGiftAuctionState, (byte) 3));
                        break;
                    } else {
                        g55Var.f(j2, tL_StarGiftAuctionState);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.I1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    an.h3(new yi2((Object) launchActivity, (Object) l, this.b, (byte) 28));
                    break;
                }
                break;
            default:
                wp7 wp7Var = (wp7) obj3;
                if (((TLRPC.Bool) obj) != null) {
                    wp7Var.j3(0, j, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ y00(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
