// default package

import android.app.Activity;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zpc implements bz5, ed {
    public final /* synthetic */ TLRPC.User a;
    public final /* synthetic */ TLRPC.Chat b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Activity h;
    public final /* synthetic */ e n;
    public final /* synthetic */ k5 r;

    public /* synthetic */ zpc(TLRPC.User user, TLRPC.Chat chat, String str, boolean z, boolean z2, boolean z3, Activity activity, e eVar, k5 k5Var) {
        this.a = user;
        this.b = chat;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.h = activity;
        this.n = eVar;
        this.r = k5Var;
    }

    @Override // bz5
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        boolean z4 = this.d;
        Activity activity = this.h;
        k5 k5Var = this.r;
        TLRPC.Chat chat = this.b;
        String str = this.c;
        if (z4 && z2) {
            jc5.N0((LaunchActivity) activity, k5Var, chat, inputPeer, z, str);
            return;
        }
        TLRPC.User user = this.a;
        boolean z5 = this.e;
        boolean z6 = this.f;
        e eVar = this.n;
        if (z || str == null) {
            gqc.b(user, chat, str, inputPeer, z, z5, z6, z4, activity, eVar, k5Var, false, true, z3);
            return;
        }
        fqc fqcVar = new fqc(activity, chat, user, chat, str, inputPeer, z5, z6, z4, activity, eVar, k5Var, z3);
        if (eVar != null) {
            eVar.showDialog(fqcVar);
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        final TLRPC.User user = this.a;
        final TLRPC.Chat chat = this.b;
        final String str = this.c;
        final boolean z = this.d;
        final boolean z2 = this.e;
        final boolean z3 = this.f;
        final Activity activity = this.h;
        final e eVar = this.n;
        final k5 k5Var = this.r;
        if (sharedInstance != null) {
            VoIPService.getSharedInstance().hangUp(new Runnable() { // from class: bqc
                @Override // java.lang.Runnable
                public final void run() {
                    gqc.a = 0L;
                    gqc.b(TLRPC.User.this, chat, str, null, false, z, z2, z3, activity, eVar, k5Var, true, true, false);
                }
            });
        } else {
            gqc.b(user, chat, str, null, false, z, z2, z3, activity, eVar, k5Var, true, true, false);
        }
    }

    public /* synthetic */ zpc(boolean z, Activity activity, k5 k5Var, TLRPC.Chat chat, String str, TLRPC.User user, boolean z2, boolean z3, e eVar) {
        this.d = z;
        this.h = activity;
        this.r = k5Var;
        this.b = chat;
        this.c = str;
        this.a = user;
        this.e = z2;
        this.f = z3;
        this.n = eVar;
    }
}
