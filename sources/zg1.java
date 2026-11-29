// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c61 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ int e;
    public final /* synthetic */ my0 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ wqb n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object w;

    public /* synthetic */ zg1(c61 c61Var, tmb tmbVar, ye7 ye7Var, long j, TLRPC.User user, String[] strArr, int i, my0 my0Var, boolean z, wqb wqbVar) {
        this.b = c61Var;
        this.r = tmbVar;
        this.s = ye7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = my0Var;
        this.h = z;
        this.n = wqbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.w;
        Object obj2 = this.s;
        Object obj3 = this.r;
        switch (b) {
            case 0:
                long[] jArr = (long[]) obj3;
                final TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj2;
                final Context context = (Context) obj;
                final c61 c61Var = this.b;
                if (!c61Var.R) {
                    c61Var.setLoading(true);
                    final long j = jArr[0];
                    TL_payments.connectStarRefBot connectstarrefbot = new TL_payments.connectStarRefBot();
                    final int i = this.e;
                    connectstarrefbot.bot = ye7.t1(i).p1(starrefprogram.bot_id);
                    connectstarrefbot.peer = ye7.t1(i).k1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final my0 my0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final wqb wqbVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(connectstarrefbot, new RequestDelegate() { // from class: ah1
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            hm.c3(new eh1(c61.this, tLObject, i, j, my0Var, starrefprogram, j2, z, context, wqbVar, user, tL_error));
                        }
                    });
                    break;
                }
                break;
            default:
                tmb tmbVar = (tmb) obj3;
                lk8 lk8Var = tmbVar.h;
                final ye7 ye7Var = (ye7) obj2;
                String[] strArr = (String[]) obj;
                final c61 c61Var2 = this.b;
                if (!c61Var2.R) {
                    EditTextBoldCursor textView = lk8Var.getTextView();
                    if (textView.getText().toString().trim().length() > 16) {
                        float f = -tmbVar.E;
                        tmbVar.E = f;
                        hm.A3(f, textView, null);
                        xx0.E.a();
                        break;
                    } else {
                        c61Var2.setLoading(true);
                        hm.t1(lk8Var);
                        final TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank = new TLRPC.TL_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tL_messages_editChatParticipantRank.peer = ye7Var.k1(j3);
                        final TLRPC.User user2 = this.d;
                        tL_messages_editChatParticipantRank.participant = ye7.o1(user2);
                        tL_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        lc lcVar = new lc((byte) 0);
                        final my0 my0Var2 = this.f;
                        final boolean z2 = this.h;
                        final wqb wqbVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tL_messages_editChatParticipantRank, lcVar, new kfc() { // from class: lmb
                            @Override // kfc
                            public final void a(Object obj4, Object obj5) {
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                my0 my0Var3 = my0Var2;
                                if (updates == null) {
                                    if (tL_error != null) {
                                        um8.u(my0Var3.F, wqbVar2, tL_error, false);
                                        c61Var2.setLoading(false);
                                        return;
                                    }
                                    return;
                                }
                                long j4 = -j3;
                                long j5 = user2.id;
                                TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank2 = tL_messages_editChatParticipantRank;
                                String str = tL_messages_editChatParticipantRank2.rank;
                                ye7 ye7Var2 = ye7.this;
                                ye7Var2.E5(j4, j5, str);
                                ye7Var2.Z3(updates, false);
                                my0Var3.dismiss();
                                e S = LaunchActivity.S();
                                if (TextUtils.isEmpty(tL_messages_editChatParticipantRank2.rank) || S == null) {
                                    return;
                                }
                                v31 I = d41.b0(S).I(R.raw.contact_check, nd6.M0(z2 ? 2131743909 : 2131743908, null), tL_messages_editChatParticipantRank2.rank);
                                z21 z21Var = I.e;
                                if (z21Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                    ((FrameLayout.LayoutParams) z21Var.getLayoutParams()).width = -2;
                                    ((FrameLayout.LayoutParams) z21Var.getLayoutParams()).gravity |= 1;
                                }
                                I.j();
                            }
                        });
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ zg1(c61 c61Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, my0 my0Var, long j, boolean z, Context context, wqb wqbVar, TLRPC.User user) {
        this.b = c61Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = my0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = wqbVar;
        this.d = user;
    }
}
