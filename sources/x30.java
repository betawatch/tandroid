// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getMessages;
import org.telegram.tlgen.TLMethod_channels_searchPosts;
import org.telegram.tlgen.TLMethod_messages_getMessages;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x30 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ x30(a50 a50Var, boolean z, fi7 fi7Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = a50Var;
        this.b = z;
        this.f = fi7Var;
        this.c = z2;
        this.g = runnable;
        this.d = j;
        this.h = document;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                final a50 a50Var = (a50) callback;
                fi7 fi7Var = (fi7) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (tL_error != null) {
                    if (!ql4.r(tL_error.text)) {
                        cn.g3(new y30(a50Var, tL_error, (byte) 1));
                    } else if (!this.b && fi7Var.i1() >= 0) {
                        if (fi7.E0(fi7Var.k) < 0) {
                            final int i1 = fi7Var.i1();
                            TLMethod_channels_getMessages tLMethod_channels_getMessages = new TLMethod_channels_getMessages();
                            tLMethod_channels_getMessages.channel = pq7.v1(a50Var.a).i1(-fi7.E0(fi7Var.k));
                            tLMethod_channels_getMessages.id.add(pq7.k1(i1));
                            final byte b2 = 1;
                            ConnectionsManager.getInstance(a50Var.a).sendRequest(tLMethod_channels_getMessages, new RequestDelegate() { // from class: z30
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b3 = b2;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = i1;
                                    final a50 a50Var2 = a50Var;
                                    final byte b4 = 1;
                                    final byte b5 = 0;
                                    switch (b3) {
                                        case 0:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    cn.g3(new y30(a50Var2, tL_error2, (byte) 3));
                                                    break;
                                                }
                                            } else {
                                                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < messages_messages.messages.size()) {
                                                        if (messages_messages.messages.get(i2).id == i) {
                                                            message = messages_messages.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (message == null) {
                                                    cn.g3(new Runnable() { // from class: b40
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b4;
                                                            a50 a50Var3 = a50Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new d61((FrameLayout) a50Var3.b, a50Var3.K0).t(xo6.a0(null, null, 2131743324, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new d61((FrameLayout) a50Var3.b, a50Var3.K0).t(xo6.a0(null, null, 2131743324, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    a50Var2.H0(new fi7(a50Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    cn.g3(new y30(a50Var2, tL_error2, (byte) 2));
                                                    break;
                                                }
                                            } else {
                                                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < messages_messages2.messages.size()) {
                                                        if (messages_messages2.messages.get(i3).id == i) {
                                                            message = messages_messages2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (message == null) {
                                                    cn.g3(new Runnable() { // from class: b40
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            a50 a50Var3 = a50Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new d61((FrameLayout) a50Var3.b, a50Var3.K0).t(xo6.a0(null, null, 2131743324, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new d61((FrameLayout) a50Var3.b, a50Var3.K0).t(xo6.a0(null, null, 2131743324, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    a50Var2.H0(new fi7(a50Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        } else {
                            final int i12 = fi7Var.i1();
                            TLMethod_messages_getMessages tLMethod_messages_getMessages = new TLMethod_messages_getMessages();
                            tLMethod_messages_getMessages.id.add(pq7.k1(i12));
                            final byte b3 = 0;
                            ConnectionsManager.getInstance(a50Var.a).sendRequest(tLMethod_messages_getMessages, new RequestDelegate() { // from class: z30
                                @Override // org.telegram.tgnet.RequestDelegate
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b32 = b3;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = i12;
                                    final a50 a50Var2 = a50Var;
                                    final byte b4 = 1;
                                    final byte b5 = 0;
                                    switch (b32) {
                                        case 0:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    cn.g3(new y30(a50Var2, tL_error2, (byte) 3));
                                                    break;
                                                }
                                            } else {
                                                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < messages_messages.messages.size()) {
                                                        if (messages_messages.messages.get(i2).id == i) {
                                                            message = messages_messages.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (message == null) {
                                                    cn.g3(new Runnable() { // from class: b40
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b4;
                                                            a50 a50Var3 = a50Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new d61((FrameLayout) a50Var3.b, a50Var3.K0).t(xo6.a0(null, null, 2131743324, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new d61((FrameLayout) a50Var3.b, a50Var3.K0).t(xo6.a0(null, null, 2131743324, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    a50Var2.H0(new fi7(a50Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                                                if (tL_error2 != null) {
                                                    cn.g3(new y30(a50Var2, tL_error2, (byte) 2));
                                                    break;
                                                }
                                            } else {
                                                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < messages_messages2.messages.size()) {
                                                        if (messages_messages2.messages.get(i3).id == i) {
                                                            message = messages_messages2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (message == null) {
                                                    cn.g3(new Runnable() { // from class: b40
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            byte b6 = b5;
                                                            a50 a50Var3 = a50Var2;
                                                            switch (b6) {
                                                                case 0:
                                                                    new d61((FrameLayout) a50Var3.b, a50Var3.K0).t(xo6.a0(null, null, 2131743324, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                                default:
                                                                    new d61((FrameLayout) a50Var3.b, a50Var3.K0).t(xo6.a0(null, null, 2131743324, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    break;
                                                } else {
                                                    a50Var2.H0(new fi7(a50Var2.a, message, false, true), z2, runnable2, true);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        cn.g3(new y30(a50Var, tL_error, (byte) 0));
                        break;
                    }
                }
                cn.g3(new fj2(a50Var, this.d, z, document, runnable));
                break;
            default:
                final n09 n09Var = (n09) callback;
                final pq7 pq7Var = (pq7) obj3;
                final TLMethod_channels_searchPosts tLMethod_channels_searchPosts = (TLMethod_channels_searchPosts) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                cn.g3(new Runnable() { // from class: m09
                    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
                    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5 A[ADDED_TO_REGION] */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x00de  */
                    /* JADX WARN: Removed duplicated region for block: B:48:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        int i;
                        n09 n09Var2 = n09.this;
                        int i2 = n09Var2.b;
                        yuc yucVar = n09Var2.c;
                        n09Var2.O = -1;
                        boolean z4 = false;
                        n09Var2.w = false;
                        n09Var2.L.setLoading(false);
                        TLObject tLObject2 = tLObject;
                        boolean z5 = tLObject2 instanceof TLRPC.messages_Messages;
                        long j2 = j;
                        if (!z5) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 == null || !tL_error2.text.startsWith("FLOOD_WAIT_") || !tL_error2.text.contains("_OR_STARS_")) {
                                if (tL_error2 != null) {
                                    if ("PREMIUM_ACCOUNT_REQUIRED".equalsIgnoreCase(tL_error2.text)) {
                                        n09Var2.d();
                                        yucVar.j3.O(true);
                                        return;
                                    } else {
                                        if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error2.text)) {
                                            n09Var2.d();
                                            yucVar.j3.O(true);
                                            ygb.v(i2, false).n(new jv(n09Var2, j2, (byte) 29), true, true);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                return;
                            }
                            Matcher matcher = Pattern.compile("FLOOD_WAIT_(\\d+)_OR_STARS_(\\d+)").matcher(tL_error2.text);
                            if (matcher == null || !matcher.matches()) {
                                return;
                            }
                            int parseInt = Integer.parseInt(matcher.group(1));
                            int parseInt2 = Integer.parseInt(matcher.group(2));
                            TLRPC.SearchPostsFlood searchPostsFlood = n09Var2.d;
                            if (searchPostsFlood != null) {
                                searchPostsFlood.flags |= 2;
                                searchPostsFlood.wait_till = connectionsManager.getCurrentTime() + parseInt;
                                n09Var2.d.stars_amount = parseInt2;
                            }
                            n09Var2.d();
                            yucVar.j3.O(true);
                            return;
                        }
                        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                        ArrayList<TLRPC.User> arrayList = messages_messages.users;
                        pq7 pq7Var2 = pq7Var;
                        pq7Var2.o4(arrayList, false);
                        pq7Var2.h4(messages_messages.chats, false);
                        TLRPC.SearchPostsFlood searchPostsFlood2 = messages_messages.search_flood;
                        if (searchPostsFlood2 != null) {
                            n09Var2.d = searchPostsFlood2;
                        }
                        boolean z6 = z2;
                        ArrayList arrayList2 = z6 ? n09Var2.e : n09Var2.n;
                        boolean isEmpty = arrayList2.isEmpty();
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        int size = arrayList3.size();
                        int i3 = 0;
                        while (i3 < size) {
                            TLRPC.Message message = arrayList3.get(i3);
                            i3++;
                            fi7 fi7Var2 = new fi7(i2, message, z4, z4);
                            if (!z6) {
                                fi7Var2.Y5(tLMethod_channels_searchPosts.query, true);
                            }
                            arrayList2.add(fi7Var2);
                            z4 = false;
                        }
                        if (!z6) {
                            if (!(messages_messages instanceof TLRPC.TL_messages_messagesSlice)) {
                                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                                    i = 0;
                                    n09Var2.r = 0;
                                    n09Var2.s = true;
                                } else {
                                    i = 0;
                                    if (messages_messages instanceof TLRPC.TL_messages_channelMessages) {
                                        n09Var2.r = 0;
                                        n09Var2.s = true;
                                    }
                                }
                                n09Var2.d();
                                if (isEmpty) {
                                    yucVar.B0(i);
                                }
                                yucVar.j3.O(true);
                                if (!arrayList2.isEmpty() && (!z6 ? !n09Var2.s : !n09Var2.h)) {
                                    cn.g3(new f57(n09Var2, z6, arrayList2, (byte) 15));
                                }
                                if (z3 || j2 <= 0 || z6) {
                                    return;
                                }
                                y50.w(xo6.H(',', "SearchPaidStars", (int) j2), d61.b0(n09Var2.a), R.raw.stars_topup, 36);
                                return;
                            }
                            n09Var2.r = messages_messages.next_rate;
                            n09Var2.s = (messages_messages.flags & 1) == 0;
                            i = 0;
                            n09Var2.d();
                            if (isEmpty) {
                            }
                            yucVar.j3.O(true);
                            if (!arrayList2.isEmpty()) {
                                cn.g3(new f57(n09Var2, z6, arrayList2, (byte) 15));
                            }
                            if (z3) {
                                return;
                            } else {
                                return;
                            }
                        }
                        if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                            n09Var2.f = messages_messages.next_rate;
                            n09Var2.h = (messages_messages.flags & 1) == 0;
                            i = 0;
                            n09Var2.d();
                            if (isEmpty) {
                            }
                            yucVar.j3.O(true);
                            if (!arrayList2.isEmpty()) {
                            }
                            if (z3) {
                            }
                        } else {
                            if (messages_messages instanceof TLRPC.TL_messages_messages) {
                                i = 0;
                                n09Var2.f = 0;
                                n09Var2.h = true;
                            } else {
                                i = 0;
                                if (messages_messages instanceof TLRPC.TL_messages_channelMessages) {
                                    n09Var2.f = 0;
                                    n09Var2.h = true;
                                }
                            }
                            n09Var2.d();
                            if (isEmpty) {
                            }
                            yucVar.j3.O(true);
                            if (!arrayList2.isEmpty()) {
                            }
                            if (z3) {
                            }
                        }
                    }
                });
                break;
        }
    }

    public /* synthetic */ x30(n09 n09Var, pq7 pq7Var, boolean z, TLMethod_channels_searchPosts tLMethod_channels_searchPosts, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = n09Var;
        this.f = pq7Var;
        this.b = z;
        this.g = tLMethod_channels_searchPosts;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}
