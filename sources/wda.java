// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_contacts_search;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class wda {
    public vda a;
    public ArrayList k;
    public ArrayList l;
    public String n;
    public final boolean o;
    public ArrayList q;
    public HashMap r;
    public final ArrayList b = new ArrayList();
    public String c = null;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final mv6 f = new mv6();
    public final ArrayList g = new ArrayList();
    public final mv6 h = new mv6();
    public final mv6 i = new mv6();
    public final ArrayList j = new ArrayList();
    public final int m = hwc.w0;
    public boolean p = true;
    public boolean s = false;

    public wda(boolean z) {
        this.o = z;
    }

    public final void a(CharSequence charSequence) {
        if (charSequence != null) {
            Matcher matcher = Pattern.compile("(^|\\s)#[^0-9][\\w@.]+").matcher(charSequence);
            boolean z = false;
            while (matcher.find()) {
                int start = matcher.start();
                int end = matcher.end();
                if (charSequence.charAt(start) != '@' && charSequence.charAt(start) != '#') {
                    start++;
                }
                String charSequence2 = charSequence.subSequence(start, end).toString();
                if (this.r == null) {
                    this.r = new HashMap();
                    this.q = new ArrayList();
                }
                uda udaVar = (uda) this.r.get(charSequence2);
                if (udaVar == null) {
                    udaVar = new uda();
                    udaVar.a = charSequence2;
                    this.r.put(charSequence2, udaVar);
                } else {
                    this.q.remove(udaVar);
                }
                udaVar.b = (int) (System.currentTimeMillis() / 1000);
                this.q.add(0, udaVar);
                z = true;
            }
            if (z) {
                et7.a0(this.m).a.b(new hw9(this, this.q, (byte) 24));
            }
        }
    }

    public final void b() {
        this.e.clear();
        this.f.b();
        this.d.clear();
    }

    public final void c() {
        this.q = new ArrayList();
        this.r = new HashMap();
        et7.a0(this.m).a.b(new tda(this, (byte) 1));
    }

    public boolean d(TLObject tLObject) {
        return true;
    }

    public final boolean e() {
        return this.b.size() > 0;
    }

    public final void f(ArrayList arrayList, ArrayList arrayList2) {
        int size;
        TLRPC.Chat chat;
        this.k = arrayList;
        this.l = arrayList2;
        mv6 mv6Var = this.f;
        if (mv6Var.m() != 0) {
            int i = 0;
            if (arrayList != null) {
                size = arrayList.size();
            } else if (arrayList2 == null) {
                return;
            } else {
                size = 0;
            }
            int size2 = (arrayList2 == null ? 0 : arrayList2.size()) + size;
            while (i < size2) {
                Object obj = i < size ? arrayList.get(i) : arrayList2.get(i - size);
                if (obj instanceof ds3) {
                    obj = ((ds3) obj).a;
                }
                if (obj instanceof ywa) {
                    obj = ((ywa) obj).b;
                }
                boolean z = obj instanceof TLRPC.User;
                ArrayList arrayList3 = this.d;
                ArrayList arrayList4 = this.e;
                if (z) {
                    TLRPC.User user = (TLRPC.User) obj;
                    TLRPC.User user2 = (TLRPC.User) mv6Var.f(user.id);
                    if (user2 != null) {
                        arrayList4.remove(user2);
                        arrayList3.remove(user2);
                        mv6Var.l(user2.id);
                    }
                    long j = user.id;
                    mv6 mv6Var2 = this.h;
                    TLObject tLObject = (TLObject) mv6Var2.f(j);
                    if (tLObject != null) {
                        this.g.remove(tLObject);
                        mv6Var2.l(user.id);
                    }
                    long j2 = user.id;
                    mv6 mv6Var3 = this.i;
                    Object f = mv6Var3.f(j2);
                    if (f != null) {
                        this.j.remove(f);
                        mv6Var3.l(user.id);
                    }
                } else if ((obj instanceof TLRPC.Chat) && (chat = (TLRPC.Chat) mv6Var.f(-((TLRPC.Chat) obj).id)) != null) {
                    arrayList4.remove(chat);
                    arrayList3.remove(chat);
                    mv6Var.l(-chat.id);
                }
                i++;
            }
        }
    }

    public final void g(String str, boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, int i, int i2) {
        h(str, z, z2, z3, z4, false, j, z5, i, i2, 0L, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0198 A[LOOP:2: B:56:0x0192->B:58:0x0198, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(final String str, boolean z, final boolean z2, final boolean z3, boolean z4, final boolean z5, long j, boolean z6, int i, final int i2, final long j2, final Runnable runnable) {
        int i3;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int i4;
        int size;
        int i5;
        boolean z11;
        String str2;
        TLRPC.ChannelParticipantsFilter tL_channelParticipantsSearch;
        ArrayList arrayList = this.b;
        int size2 = arrayList.size();
        int i6 = 0;
        while (true) {
            i3 = this.m;
            if (i6 >= size2) {
                break;
            }
            Object obj = arrayList.get(i6);
            i6++;
            ConnectionsManager.getInstance(i3).cancelRequest(((Integer) obj).intValue(), true);
        }
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        mv6 mv6Var = this.f;
        ArrayList arrayList3 = this.e;
        mv6 mv6Var2 = this.h;
        ArrayList arrayList4 = this.g;
        mv6 mv6Var3 = this.i;
        ArrayList arrayList5 = this.j;
        if (str == null) {
            arrayList4.clear();
            mv6Var2.b();
            arrayList3.clear();
            mv6Var.b();
            arrayList2.clear();
            arrayList5.clear();
            mv6Var3.b();
            this.a.l(i2);
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        if (str.length() > 0) {
            if (j != 0) {
                TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
                if (i == 1) {
                    tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsAdmins();
                    tLMethod_channels_getParticipants.filter = tL_channelParticipantsSearch;
                } else if (i == 3) {
                    tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsBanned();
                    tLMethod_channels_getParticipants.filter = tL_channelParticipantsSearch;
                } else if (i == 0) {
                    tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsKicked();
                    tLMethod_channels_getParticipants.filter = tL_channelParticipantsSearch;
                } else {
                    tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
                    tLMethod_channels_getParticipants.filter = tL_channelParticipantsSearch;
                }
                tL_channelParticipantsSearch.q = str;
                tLMethod_channels_getParticipants.limit = 50;
                tLMethod_channels_getParticipants.offset = 0;
                tLMethod_channels_getParticipants.channel = pq7.v1(i3).i1(j);
                z8 = z4;
                arrayList6.add(new Pair(tLMethod_channels_getParticipants, new cm1((Object) this, (Object) str, z8, (byte) 14)));
            } else {
                z8 = z4;
                this.n = str.toLowerCase();
            }
            z7 = true;
            z9 = false;
        } else {
            z7 = true;
            z8 = z4;
            arrayList4.clear();
            mv6Var2.b();
            z9 = true;
        }
        if (z) {
            if (str.length() <= 0) {
                arrayList3.clear();
                mv6Var.b();
                arrayList2.clear();
                z10 = false;
                if (!z5 && z6 && str.startsWith("+") && str.length() > 3) {
                    arrayList5.clear();
                    mv6Var3.b();
                    String i7 = ao8.i(str, false);
                    ArrayList arrayList7 = j03.r(i3).i0;
                    size = arrayList7.size();
                    z11 = false;
                    for (i5 = 0; i5 < size; i5++) {
                        TLRPC.User a2 = pq7.v1(i3).a2(Long.valueOf(((TLRPC.TL_contact) arrayList7.get(i5)).user_id));
                        if (a2 != null && (str2 = a2.phone) != null && str2.startsWith(i7)) {
                            if (!z11) {
                                z11 = a2.phone.length() == i7.length() ? z7 : false;
                            }
                            arrayList5.add(a2);
                            mv6Var3.k(a2.id, a2);
                        }
                    }
                    if (!z11) {
                        arrayList5.add("section");
                        arrayList5.add(i7);
                    }
                    z10 = false;
                }
                AtomicInteger atomicInteger = new AtomicInteger(0);
                ArrayList arrayList8 = new ArrayList();
                i4 = 0;
                while (i4 < arrayList6.size()) {
                    TLMethod<?> tLMethod = (TLMethod) ((Pair) arrayList6.get(i4)).first;
                    arrayList8.add(null);
                    final AtomicInteger atomicInteger2 = new AtomicInteger();
                    final AtomicInteger atomicInteger3 = atomicInteger;
                    final ArrayList arrayList9 = arrayList8;
                    final int i8 = i4;
                    final ArrayList arrayList10 = arrayList6;
                    atomicInteger2.set(ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new RequestDelegate() { // from class: rda
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            final wda wdaVar = wda.this;
                            final ArrayList arrayList11 = arrayList9;
                            final int i9 = i8;
                            final AtomicInteger atomicInteger4 = atomicInteger2;
                            final AtomicInteger atomicInteger5 = atomicInteger3;
                            final ArrayList arrayList12 = arrayList10;
                            final int i10 = i2;
                            final Runnable runnable2 = runnable;
                            cn.g3(new Runnable() { // from class: sda
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Pair pair = new Pair(tLObject, tL_error);
                                    ArrayList arrayList13 = arrayList11;
                                    arrayList13.set(i9, pair);
                                    Integer valueOf = Integer.valueOf(atomicInteger4.get());
                                    wda wdaVar2 = wda.this;
                                    ArrayList arrayList14 = wdaVar2.b;
                                    if (arrayList14.contains(valueOf)) {
                                        arrayList14.remove(valueOf);
                                        int incrementAndGet = atomicInteger5.incrementAndGet();
                                        ArrayList arrayList15 = arrayList12;
                                        if (incrementAndGet == arrayList15.size()) {
                                            for (int i11 = 0; i11 < arrayList15.size(); i11++) {
                                                RequestDelegate requestDelegate = (RequestDelegate) ((Pair) arrayList15.get(i11)).second;
                                                Pair pair2 = (Pair) arrayList13.get(i11);
                                                if (pair2 != null) {
                                                    requestDelegate.run((TLObject) pair2.first, (TLRPC.TL_error) pair2.second);
                                                }
                                            }
                                            wdaVar2.i();
                                            ArrayList arrayList16 = wdaVar2.k;
                                            if (arrayList16 != null) {
                                                wdaVar2.f(arrayList16, wdaVar2.l);
                                            }
                                            ArrayList arrayList17 = wdaVar2.d;
                                            ArrayList arrayList18 = wdaVar2.e;
                                            mv6 mv6Var4 = wdaVar2.f;
                                            vda vdaVar = wdaVar2.a;
                                            if (vdaVar != null) {
                                                mv6 H0 = vdaVar.H0();
                                                if (H0 != null) {
                                                    int m = H0.m();
                                                    for (int i12 = 0; i12 < m; i12++) {
                                                        TLRPC.User user = (TLRPC.User) mv6Var4.f(H0.j(i12));
                                                        if (user != null) {
                                                            arrayList18.remove(user);
                                                            arrayList17.remove(user);
                                                            mv6Var4.l(user.id);
                                                        }
                                                    }
                                                }
                                                mv6 u0 = wdaVar2.a.u0();
                                                if (u0 != null) {
                                                    int m2 = u0.m();
                                                    for (int i13 = 0; i13 < m2; i13++) {
                                                        TLRPC.User user2 = (TLRPC.User) mv6Var4.f(u0.j(i13));
                                                        if (user2 != null) {
                                                            arrayList18.remove(user2);
                                                            arrayList17.remove(user2);
                                                            mv6Var4.l(user2.id);
                                                        }
                                                    }
                                                }
                                            }
                                            wdaVar2.a.l(i10);
                                            Runnable runnable3 = runnable2;
                                            if (runnable3 != null) {
                                                runnable3.run();
                                            }
                                        }
                                    }
                                }
                            });
                        }
                    }));
                    arrayList.add(Integer.valueOf(atomicInteger2.get()));
                    i4 = i8 + 1;
                    arrayList6 = arrayList10;
                    atomicInteger = atomicInteger3;
                    arrayList8 = arrayList9;
                }
                if (z10) {
                    return;
                }
                this.a.l(i2);
                return;
            }
            TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
            tLMethod_contacts_search.q = str;
            tLMethod_contacts_search.limit = 20;
            final boolean z12 = z8;
            arrayList6.add(new Pair(tLMethod_contacts_search, new RequestDelegate() { // from class: qda
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    boolean z13;
                    boolean z14;
                    boolean z15;
                    boolean z16;
                    mv6 mv6Var4;
                    TLRPC.Chat chat;
                    TLRPC.User user;
                    TLRPC.TL_contacts_found tL_contacts_found;
                    mv6 mv6Var5;
                    ArrayList<TLRPC.Peer> arrayList11;
                    boolean z17;
                    TLRPC.Chat chat2;
                    TLRPC.User user2;
                    mv6 mv6Var6;
                    wda wdaVar = wda.this;
                    boolean z18 = wdaVar.o;
                    int i9 = wdaVar.m;
                    ArrayList arrayList12 = wdaVar.d;
                    ArrayList arrayList13 = wdaVar.e;
                    mv6 mv6Var7 = wdaVar.f;
                    if (wdaVar.a.i1(i2) && tL_error == null) {
                        TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) tLObject;
                        arrayList13.clear();
                        mv6Var7.b();
                        arrayList12.clear();
                        pq7.v1(i9).h4(tL_contacts_found2.chats, false);
                        pq7.v1(i9).o4(tL_contacts_found2.users, false);
                        et7.a0(i9).q1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                        mv6 mv6Var8 = new mv6();
                        mv6 mv6Var9 = new mv6();
                        for (int i10 = 0; i10 < tL_contacts_found2.chats.size(); i10++) {
                            TLRPC.Chat chat3 = tL_contacts_found2.chats.get(i10);
                            mv6Var8.k(chat3.id, chat3);
                        }
                        for (int i11 = 0; i11 < tL_contacts_found2.users.size(); i11++) {
                            TLRPC.User user3 = tL_contacts_found2.users.get(i11);
                            mv6Var9.k(user3.id, user3);
                        }
                        int i12 = 0;
                        while (true) {
                            z13 = z2;
                            z14 = z5;
                            z15 = z3;
                            z16 = z12;
                            if (i12 >= 2) {
                                break;
                            }
                            if (i12 != 0) {
                                arrayList11 = tL_contacts_found2.results;
                            } else if (z18) {
                                arrayList11 = tL_contacts_found2.my_results;
                            } else {
                                z17 = z18;
                                i12++;
                                mv6Var8 = mv6Var8;
                                z18 = z17;
                            }
                            z17 = z18;
                            int i13 = 0;
                            while (i13 < arrayList11.size()) {
                                TLRPC.Peer peer = arrayList11.get(i13);
                                boolean z19 = z16;
                                int i14 = i13;
                                long j3 = peer.user_id;
                                if (j3 != 0) {
                                    user2 = (TLRPC.User) mv6Var9.f(j3);
                                    chat2 = null;
                                } else {
                                    long j4 = peer.chat_id;
                                    if (j4 != 0) {
                                        chat2 = (TLRPC.Chat) mv6Var8.f(j4);
                                    } else {
                                        long j5 = peer.channel_id;
                                        if (j5 != 0) {
                                            chat2 = (TLRPC.Chat) mv6Var8.f(j5);
                                        } else {
                                            chat2 = null;
                                            user2 = null;
                                        }
                                    }
                                    user2 = null;
                                }
                                if (chat2 != null) {
                                    if (z13 && ((!z14 || hh2.b(chat2)) && ((wdaVar.p || !hh2.r0(chat2)) && wdaVar.d(chat2)))) {
                                        arrayList13.add(chat2);
                                        mv6Var7.k(-chat2.id, chat2);
                                    }
                                } else if (user2 != null && !z14 && ((z15 || !user2.bot) && ((z19 || !user2.self) && ((wdaVar.p || i12 != 1 || user2.contact) && wdaVar.d(user2))))) {
                                    arrayList13.add(user2);
                                    mv6Var6 = mv6Var8;
                                    mv6Var7.k(user2.id, user2);
                                    mv6Var8 = mv6Var6;
                                    i13 = i14 + 1;
                                    z16 = z19;
                                }
                                mv6Var6 = mv6Var8;
                                mv6Var8 = mv6Var6;
                                i13 = i14 + 1;
                                z16 = z19;
                            }
                            i12++;
                            mv6Var8 = mv6Var8;
                            z18 = z17;
                        }
                        mv6 mv6Var10 = mv6Var8;
                        if (!z18) {
                            int i15 = 0;
                            while (i15 < tL_contacts_found2.my_results.size()) {
                                TLRPC.Peer peer2 = tL_contacts_found2.my_results.get(i15);
                                long j6 = peer2.user_id;
                                if (j6 != 0) {
                                    mv6Var4 = mv6Var10;
                                    user = (TLRPC.User) mv6Var9.f(j6);
                                    chat = null;
                                } else {
                                    long j7 = peer2.chat_id;
                                    if (j7 != 0) {
                                        mv6Var4 = mv6Var10;
                                        chat = (TLRPC.Chat) mv6Var4.f(j7);
                                    } else {
                                        mv6Var4 = mv6Var10;
                                        long j8 = peer2.channel_id;
                                        if (j8 != 0) {
                                            chat = (TLRPC.Chat) mv6Var4.f(j8);
                                        } else {
                                            chat = null;
                                            user = null;
                                        }
                                    }
                                    user = null;
                                }
                                long j9 = j2;
                                if (chat == null) {
                                    tL_contacts_found = tL_contacts_found2;
                                    mv6Var5 = mv6Var9;
                                    if (user != null && !z14 && ((z15 || !user.bot) && ((z16 || !user.self) && user.id != j9 && wdaVar.d(user)))) {
                                        arrayList12.add(user);
                                        mv6Var7.k(user.id, user);
                                    }
                                } else if (!z13 || (z14 && !hh2.b(chat))) {
                                    tL_contacts_found = tL_contacts_found2;
                                    mv6Var5 = mv6Var9;
                                } else {
                                    tL_contacts_found = tL_contacts_found2;
                                    mv6Var5 = mv6Var9;
                                    if ((-chat.id) != j9 && wdaVar.d(chat)) {
                                        arrayList12.add(chat);
                                        mv6Var7.k(-chat.id, chat);
                                    }
                                }
                                i15++;
                                tL_contacts_found2 = tL_contacts_found;
                                mv6Var9 = mv6Var5;
                                mv6Var10 = mv6Var4;
                            }
                        }
                        wdaVar.c = str.toLowerCase();
                    }
                }
            }));
        }
        z10 = z9;
        if (!z5) {
            arrayList5.clear();
            mv6Var3.b();
            String i72 = ao8.i(str, false);
            ArrayList arrayList72 = j03.r(i3).i0;
            size = arrayList72.size();
            z11 = false;
            while (i5 < size) {
            }
            if (!z11) {
            }
            z10 = false;
        }
        AtomicInteger atomicInteger4 = new AtomicInteger(0);
        ArrayList arrayList82 = new ArrayList();
        i4 = 0;
        while (i4 < arrayList6.size()) {
        }
        if (z10) {
        }
    }

    public final void i() {
        mv6 mv6Var = this.f;
        if (mv6Var.m() != 0) {
            mv6 mv6Var2 = this.h;
            int m = mv6Var2.m();
            for (int i = 0; i < m; i++) {
                TLRPC.User user = (TLRPC.User) mv6Var.f(mv6Var2.j(i));
                if (user != null) {
                    this.e.remove(user);
                    this.d.remove(user);
                    mv6Var.l(user.id);
                }
            }
        }
    }
}
