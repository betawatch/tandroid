// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ TLObject r;

    public /* synthetic */ vl3(qu6 qu6Var, TLObject tLObject, ArrayList arrayList, int i, ik6 ik6Var, TLRPC.StickerSet stickerSet, TLRPC.TL_messages_allStickers tL_messages_allStickers, int i2) {
        this.a = (byte) 2;
        this.b = qu6Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = ik6Var;
        this.f = stickerSet;
        this.r = tL_messages_allStickers;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        ArrayList arrayList = this.n;
        int i2 = this.d;
        TLObject tLObject = this.r;
        Object obj = this.f;
        Object obj2 = this.e;
        int i3 = this.c;
        TLObject tLObject2 = this.h;
        Object obj3 = this.b;
        int i4 = 0;
        switch (b) {
            case 0:
                fm3 fm3Var = (fm3) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = (String) obj;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) tLObject;
                yl3 yl3Var = fm3Var.k0;
                ArrayList arrayList2 = fm3Var.I;
                int i5 = fm3Var.t0;
                if (i3 == fm3Var.U && (i2 <= 0 || i2 == fm3Var.e0)) {
                    fm3Var.E0--;
                    if (tL_error == null) {
                        fm3Var.c0 = str;
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        uh7.a0(i5).n1(messages_messages.users, messages_messages.chats, true, true);
                        ef7.s1(i5).j4(messages_messages.users, false);
                        ef7.s1(i5).c4(messages_messages.chats, false);
                        if (tL_messages_search.add_offset == 0) {
                            arrayList2.clear();
                        }
                        fm3Var.d0 = messages_messages.next_rate;
                        for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                            TLRPC.Message message = messages_messages.messages.get(i6);
                            int i7 = ef7.s1(i5).U.get(a77.B0(message));
                            if (i7 == 0 || message.id > i7) {
                                arrayList2.add((a77) arrayList.get(i6));
                            }
                        }
                        fm3Var.O = true;
                        fm3Var.Y = messages_messages.messages.size() != 20;
                        if (i2 > 0) {
                            fm3Var.h0 = i2;
                            if (fm3Var.g0 != i2) {
                                fm3Var.s.clear();
                            }
                            if (fm3Var.f0 != i2) {
                                yl3Var.b();
                            }
                        }
                        yl3Var.f(fm3Var.s, fm3Var.w0);
                        oj3 oj3Var = fm3Var.V;
                        if (oj3Var != null) {
                            oj3Var.d(fm3Var.E0 > 0, true);
                            fm3Var.V.c();
                        }
                        fm3Var.f();
                    }
                }
                fm3Var.R = 0;
                break;
            case 1:
                fm3 fm3Var2 = (fm3) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                String str2 = (String) obj;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) tLObject;
                yl3 yl3Var2 = fm3Var2.k0;
                ArrayList arrayList3 = fm3Var2.J;
                ArrayList arrayList4 = fm3Var2.I;
                int i8 = fm3Var2.t0;
                if (i3 == fm3Var2.Q && (i2 <= 0 || i2 == fm3Var2.e0)) {
                    fm3Var2.E0--;
                    if (tL_error2 == null) {
                        fm3Var2.c0 = str2;
                        TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                        uh7.a0(i8).n1(messages_messages2.users, messages_messages2.chats, true, true);
                        ef7.s1(i8).j4(messages_messages2.users, false);
                        ef7.s1(i8).c4(messages_messages2.chats, false);
                        if (tL_messages_searchGlobal.offset_id == 0) {
                            arrayList3.clear();
                        }
                        fm3Var2.d0 = messages_messages2.next_rate;
                        int i9 = 0;
                        while (i9 < messages_messages2.messages.size()) {
                            TLRPC.Message message2 = messages_messages2.messages.get(i9);
                            int i10 = ef7.s1(i8).U.get(a77.B0(message2));
                            if (i10 == 0 || message2.id > i10) {
                                a77 a77Var = (a77) arrayList.get(i9);
                                if (!arrayList4.isEmpty()) {
                                    for (int i11 = i4; i11 < arrayList4.size(); i11++) {
                                        a77 a77Var2 = (a77) arrayList4.get(i11);
                                        if (a77Var2 == null || a77Var == null || a77Var.e1() != a77Var2.e1() || a77.B0(a77Var.k) != a77.B0(a77Var2.k)) {
                                        }
                                    }
                                }
                                arrayList3.add(a77Var);
                                Integer num = (Integer) (message2.out ? ef7.s1(i8).Q : ef7.s1(i8).P).get(Long.valueOf(a77.B0(message2)));
                                if (num != null) {
                                    message2.unread = num.intValue() < message2.id;
                                }
                            }
                            i9++;
                            i4 = 0;
                        }
                        fm3Var2.O = true;
                        fm3Var2.X = messages_messages2.messages.size() != 20;
                        if (i2 > 0) {
                            fm3Var2.h0 = i2;
                            if (fm3Var2.g0 != i2) {
                                fm3Var2.s.clear();
                            }
                            if (fm3Var2.f0 != i2) {
                                yl3Var2.b();
                            }
                        }
                        yl3Var2.f(fm3Var2.s, fm3Var2.w0);
                        oj3 oj3Var2 = fm3Var2.V;
                        if (oj3Var2 != null) {
                            oj3Var2.d(fm3Var2.E0 > 0, true);
                            fm3Var2.V.c();
                        }
                        fm3Var2.H0 = true;
                        fm3Var2.I0 = true;
                        i = 0;
                        fm3Var2.d = false;
                        lsb lsbVar = fm3Var2.F0;
                        if (lsbVar != null) {
                            ((TextView) lsbVar.b).setText(xd6.a0(null, null, 2131745470, fm3Var2.a0));
                        }
                        fm3Var2.f();
                        fm3Var2.P = i;
                        break;
                    }
                }
                i = 0;
                fm3Var2.P = i;
                break;
            default:
                qu6 qu6Var = (qu6) obj3;
                ik6 ik6Var = (ik6) obj2;
                TLRPC.TL_messages_allStickers tL_messages_allStickers = (TLRPC.TL_messages_allStickers) tLObject;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, tL_messages_stickerSet);
                ik6Var.k(((TLRPC.StickerSet) obj).id, tL_messages_stickerSet);
                if (ik6Var.m() == tL_messages_allStickers.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    qu6Var.B1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), tL_messages_allStickers.hash2, null);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vl3(fm3 fm3Var, int i, int i2, TLRPC.TL_error tL_error, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = fm3Var;
        this.c = i;
        this.d = i2;
        this.e = tL_error;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
