// default package

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ztb extends e37 {
    public final /* synthetic */ aub g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ztb(aub aubVar) {
        super((byte) 1);
        this.g = aubVar;
    }

    @Override // e37
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override // e37
    public final void G(long j) {
        xa7 xa7Var = MediaController.y().v0;
        if (xa7Var != null) {
            MediaController.y().f0(xa7Var, (float) ((j / 1000.0d) / xa7Var.M0()));
        }
    }

    @Override // e37
    public final void M(int i) {
        doa.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
        this.g.f();
        bm.f3(new vtb(this, (byte) 1));
    }

    @Override // e37
    public final void P(int i) {
        boolean z = i == 1 || i == 2;
        if (z != doa.J0) {
            MediaController.y().j0(z ? 2 : 0);
        }
        this.g.b.r0(doa.J0 ? 1 : 0);
        bm.f3(new vtb(this, (byte) 1));
    }

    @Override // e37
    public final void S() {
        xa7 xa7Var = MediaController.y().v0;
        if (xa7Var == null || !xa7Var.K3()) {
            return;
        }
        MediaController.y().S(false);
    }

    @Override // e37
    public final void V() {
        xa7 xa7Var = MediaController.y().v0;
        if (xa7Var == null || !xa7Var.K3()) {
            return;
        }
        MediaController.y().T();
    }

    @Override // e37
    public final void Y(long j) {
        MediaController.y().R((int) j);
    }

    @Override // e37
    public final void f(String str) {
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        aub aubVar = this.g;
        if (equals) {
            doa.D((doa.O0 + 1) % 3);
            aubVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController.y().j0(doa.J0 ? 0 : 2);
            aubVar.b.r0(doa.J0 ? 1 : 0);
        }
    }

    @Override // e37
    public final void k() {
        MediaController.y().P(MediaController.y().v0, true);
    }

    @Override // e37
    public final void n() {
        xa7 xa7Var = MediaController.y().v0;
        if (xa7Var != null) {
            MediaController.y().Q(xa7Var);
            return;
        }
        aub aubVar = this.g;
        if (aubVar.d != 0) {
            q(a37.p(new StringBuilder(), aubVar.d, "_0"), null);
        }
    }

    @Override // e37
    public final void q(String str, Bundle bundle) {
        aub aubVar = this.g;
        s37 s37Var = aubVar.b;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] split = str.split("_");
        if (split.length == 2) {
            byte b = 0;
            try {
                long parseLong = Long.parseLong(split[0]);
                int parseInt = Integer.parseInt(split[1]);
                ArrayList arrayList = (ArrayList) aubVar.j.f(parseLong);
                if (arrayList == null) {
                    aubVar.e(new ytb(this, str, bundle, b), parseLong);
                    return;
                }
                ArrayList arrayList2 = (ArrayList) aubVar.k.f(parseLong);
                if (parseInt < 0 || parseInt >= arrayList.size()) {
                    return;
                }
                aubVar.d = parseLong;
                ij7.s1(aubVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                MediaController.y().m0(arrayList, (xa7) arrayList.get(parseInt), 0L, false, null, 0L);
                s37Var.p0(arrayList2);
                if (ri3.D(parseLong)) {
                    TLRPC.User user = (TLRPC.User) aubVar.h.f(parseLong);
                    ((f37) s37Var.b).a.setQueueTitle(user != null ? by2.m(0, user.first_name, user.last_name) : "DELETED USER");
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) aubVar.i.f(-parseLong);
                    ((f37) s37Var.b).a.setQueueTitle(chat != null ? chat.title : "DELETED CHAT");
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override // e37
    public final void t(String str) {
        String str2;
        aub aubVar = this.g;
        ArrayList arrayList = aubVar.g;
        if (str == null || str.length() == 0) {
            return;
        }
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            long longValue = ((Long) arrayList.get(i)).longValue();
            if (ri3.D(longValue)) {
                TLRPC.User user = (TLRPC.User) aubVar.h.f(longValue);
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
                TLRPC.Chat chat = (TLRPC.Chat) aubVar.i.f(-longValue);
                if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                    q(longValue + "_0", null);
                    return;
                }
            }
        }
    }

    @Override // e37
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
