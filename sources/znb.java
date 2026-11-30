// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class znb extends iz6 {
    public final /* synthetic */ aob g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public znb(aob aobVar) {
        super((byte) 1);
        this.g = aobVar;
    }

    @Override // iz6
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // iz6
    public final void G(long j) {
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null) {
            MediaController.z().k0(a77Var, (float) ((j / 1000.0d) / a77Var.L0()));
        }
    }

    @Override // iz6
    public final void M(int i) {
        qia.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        hl.d3(new qbb(this, (byte) 16));
    }

    @Override // iz6
    public final void P(int i) {
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != qia.J0) {
            MediaController.z().n0(z ? 2 : 0);
        }
        this.g.b.s0(qia.J0 ? 1 : 0);
        hl.d3(new qbb(this, (byte) 16));
    }

    @Override // iz6
    public final void S() {
        a77 a77Var = MediaController.z().v0;
        if (a77Var == null || !a77Var.I3()) {
            return;
        }
        MediaController.z().X(false);
    }

    @Override // iz6
    public final void V() {
        a77 a77Var = MediaController.z().v0;
        if (a77Var == null || !a77Var.I3()) {
            return;
        }
        MediaController.z().Y();
    }

    @Override // iz6
    public final void Y(long j) {
        MediaController.z().W((int) j);
    }

    @Override // iz6
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        aob aobVar = this.g;
        if (equals) {
            qia.D((qia.O0 + 1) % 3);
            aobVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.z().n0(qia.J0 ? 0 : 2);
            aobVar.b.s0(qia.J0 ? 1 : 0);
        }
    }

    @Override // iz6
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override // iz6
    public final void n() {
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null) {
            MediaController.z().V(a77Var);
            return;
        }
        aob aobVar = this.g;
        if (aobVar.d != 0) {
            q(uv6.q(new StringBuilder(), aobVar.d, "_0"), null);
        }
    }

    @Override // iz6
    public final void q(String str, Bundle bundle) {
        aob aobVar = this.g;
        wz6 wz6Var = aobVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) aobVar.j.f(parseLong);
                if (arrayList == null) {
                    aobVar.e(new lwa(this, str, bundle, (byte) 25), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) aobVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                aobVar.d = parseLong;
                ef7.s1(aobVar.c).X3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.z().q0(arrayList, (a77) arrayList.get(parseInt), 0L, false, null, 0L);
                wz6Var.q0(arrayList2);
                if (ig3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) aobVar.h.f(parseLong);
                    ((jz6) wz6Var.b).a.setQueueTitle(user != null ? wv2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) aobVar.i.f(-parseLong);
                    ((jz6) wz6Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override // iz6
    public final void t(String str) {
        String str2;
        aob aobVar = this.g;
        ArrayList arrayList = aobVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (ig3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) aobVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) aobVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // iz6
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
