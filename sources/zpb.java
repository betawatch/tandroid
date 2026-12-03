// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zpb extends z07 {
    public final /* synthetic */ aqb g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zpb(aqb aqbVar) {
        super((byte) 1);
        this.g = aqbVar;
    }

    @Override // z07
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // z07
    public final void G(long j) {
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null) {
            MediaController.y().j0(s87Var, (float) ((j / 1000.0d) / s87Var.L0()));
        }
    }

    @Override // z07
    public final void M(int i) {
        lka.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        ol.d3(new ncb(this, (byte) 18));
    }

    @Override // z07
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != lka.I0) {
            MediaController.y().m0(z ? 2 : 0);
        }
        this.g.b.x0(lka.I0 ? 1 : 0);
        ol.d3(new ncb(this, (byte) 18));
    }

    @Override // z07
    public final void S() {
        s87 s87Var = MediaController.y().v0;
        if (s87Var == null || !s87Var.I3()) {
            return;
        }
        MediaController.y().W(false);
    }

    @Override // z07
    public final void V() {
        s87 s87Var = MediaController.y().v0;
        if (s87Var == null || !s87Var.I3()) {
            return;
        }
        MediaController.y().X();
    }

    @Override // z07
    public final void Y(long j) {
        MediaController.y().V((int) j);
    }

    @Override // z07
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        aqb aqbVar = this.g;
        if (equals) {
            lka.D((lka.N0 + 1) % 3);
            aqbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.y().m0(lka.I0 ? 0 : 2);
            aqbVar.b.x0(lka.I0 ? 1 : 0);
        }
    }

    @Override // z07
    public final void k() {
        MediaController.y().T(MediaController.y().v0, true);
    }

    @Override // z07
    public final void n() {
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null) {
            MediaController.y().U(s87Var);
            return;
        }
        aqb aqbVar = this.g;
        if (aqbVar.d != 0) {
            q(my6.p(new StringBuilder(), aqbVar.d, "_0"), null);
        }
    }

    @Override // z07
    public final void q(String str, Bundle bundle) {
        aqb aqbVar = this.g;
        n17 n17Var = aqbVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) aqbVar.j.f(parseLong);
                if (arrayList == null) {
                    aqbVar.e(new iya(this, str, bundle, (byte) 25), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) aqbVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                aqbVar.d = parseLong;
                yg7.s1(aqbVar.c).X3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.y().p0(arrayList, (s87) arrayList.get(parseInt), 0L, false, null, 0L);
                n17Var.v0(arrayList2);
                if (uh3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) aqbVar.h.f(parseLong);
                    ((a17) n17Var.b).a.setQueueTitle(user != null ? ix2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) aqbVar.i.f(-parseLong);
                    ((a17) n17Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override // z07
    public final void t(String str) {
        String str2;
        aqb aqbVar = this.g;
        ArrayList arrayList = aqbVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (uh3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) aqbVar.h.f(longValue);
                if (user == null) {
                    continue;
                } else {
                    String str3 = user.first_name;
                    String lowerCase2 = str3 != null ? str3.toLowerCase() : null;
                    String str4 = user.last_name;
                    String lowerCase3 = str4 != null ? str4.toLowerCase() : null;
                    if ((lowerCase2 != null && lowerCase2.contains(lowerCase)) || (lowerCase3 != null && lowerCase3.contains(lowerCase))) {
                        q(longValue + "_0", null);
                        return;
                    }
                }
            } else {
                TLRPC.Chat chat = (TLRPC.Chat) aqbVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // z07
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
