// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.function.Predicate$-CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yh3 extends d01 {
    public int A2;
    public f8f R1;
    public final bxb S1;
    public final bxb T1;
    public final boolean U1;
    public final ArrayList V1;
    public final long W1;
    public final int X1;
    public final int Y1;
    public final Runnable Z1;
    public boolean a2;
    public final boolean b2;
    public final xh3 c2;
    public final xh3 d2;
    public final xh3 e2;
    public final xh3 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public final boolean i2;
    public boolean j2;
    public final long k2;
    public t9d l2;
    public int[] m2;
    public boolean n2;
    public boolean o2;
    public final TLRPC.TL_chatBannedRights p2;
    public final TLRPC.TL_chatBannedRights q2;
    public final ArrayList r2;
    public boolean s2;
    public final boolean t2;
    public final boolean u2;
    public boolean v2;
    public boolean w2;
    public boolean x2;
    public boolean y2;
    public float z2;

    /* JADX WARN: Code restructure failed: missing block: B:167:0x02c1, code lost:
    
        if (r5.send_stickers == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02c9, code lost:
    
        if (r5.send_gifs == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02d1, code lost:
    
        if (r5.send_games == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02d9, code lost:
    
        if (r5.send_inline == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x02e9, code lost:
    
        if (r5.send_plain == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02f1, code lost:
    
        if (r5.send_polls == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02f9, code lost:
    
        if (r5.send_reactions == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0301, code lost:
    
        if (r5.change_info == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0309, code lost:
    
        if (r5.invite_users == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0311, code lost:
    
        if (r5.pin_messages == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x031d, code lost:
    
        if (r19.U1 != false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0325, code lost:
    
        if (r5.send_photos == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x032d, code lost:
    
        if (r5.send_videos == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0335, code lost:
    
        if (r5.send_roundvideos == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x033d, code lost:
    
        if (r5.send_audios == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0345, code lost:
    
        if (r5.send_voices == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x034d, code lost:
    
        if (r5.send_docs == false) goto L234;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yh3(e eVar, bxb bxbVar, ArrayList arrayList, ArrayList arrayList2, TLRPC.ChannelParticipant[] channelParticipantArr, long j, int i, int i2, boolean z, Runnable runnable) {
        super(eVar.getContext(), eVar, false, true, 2, eVar.getResourceProvider());
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2;
        this.a2 = false;
        this.n2 = false;
        this.o2 = false;
        byte b = 1;
        this.s2 = true;
        this.v2 = true;
        this.w2 = false;
        this.x2 = false;
        this.z2 = 10.0f;
        p0(yle.u0(yle.U6, this.K0));
        this.w1 = true;
        D();
        this.H1 = true;
        this.u2 = z;
        ch9 ch9Var = this.m1;
        int i3 = this.v0;
        ch9Var.setPadding(i3, this.z1, i3, nm.M(63.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new sh3(this, (byte) 4));
        this.H1 = true;
        wh3 wh3Var = new wh3(this);
        wh3Var.m = false;
        wh3Var.C = false;
        wh3Var.o(i63.h);
        wh3Var.n(350L);
        this.m1.setItemAnimator(wh3Var);
        this.m1.z1();
        w61 w61Var = new w61(this.K0, getContext(), true);
        w61Var.f();
        w61Var.setText(fj6.M0(2131751436, null));
        w61Var.setOnClickListener(new uh3(this, (byte) 0));
        this.b.addView(w61Var, euh.f(48.0f, -1, 87, nm.M(10.0f) + this.v0, 0, nm.M(10.0f) + this.v0, nm.M(10.0f)));
        this.S1 = bxbVar;
        this.U1 = qe2.c0(bxbVar);
        this.V1 = arrayList;
        this.W1 = j;
        this.X1 = i;
        this.Y1 = i2;
        this.Z1 = runnable;
        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = bxbVar.default_banned_rights;
        this.p2 = tL_chatBannedRights3;
        TLRPC.TL_chatBannedRights tL_chatBannedRights4 = new TLRPC.TL_chatBannedRights();
        this.q2 = tL_chatBannedRights4;
        if (tL_chatBannedRights3.view_messages) {
            tL_chatBannedRights4.view_messages = true;
        }
        if (tL_chatBannedRights3.send_messages) {
            tL_chatBannedRights4.send_messages = true;
        }
        if (tL_chatBannedRights3.send_media) {
            tL_chatBannedRights4.send_media = true;
        }
        if (tL_chatBannedRights3.send_stickers) {
            tL_chatBannedRights4.send_stickers = true;
        }
        if (tL_chatBannedRights3.send_gifs) {
            tL_chatBannedRights4.send_gifs = true;
        }
        if (tL_chatBannedRights3.send_games) {
            tL_chatBannedRights4.send_games = true;
        }
        if (tL_chatBannedRights3.send_inline) {
            tL_chatBannedRights4.send_inline = true;
        }
        if (tL_chatBannedRights3.embed_links) {
            tL_chatBannedRights4.embed_links = true;
        }
        if (tL_chatBannedRights3.send_polls) {
            tL_chatBannedRights4.send_polls = true;
        }
        if (tL_chatBannedRights3.invite_users) {
            tL_chatBannedRights4.invite_users = true;
        }
        if (tL_chatBannedRights3.change_info) {
            tL_chatBannedRights4.change_info = true;
        }
        if (tL_chatBannedRights3.pin_messages) {
            tL_chatBannedRights4.pin_messages = true;
        }
        if (tL_chatBannedRights3.manage_topics) {
            tL_chatBannedRights4.manage_topics = true;
        }
        if (tL_chatBannedRights3.send_photos) {
            tL_chatBannedRights4.send_photos = true;
        }
        if (tL_chatBannedRights3.send_videos) {
            tL_chatBannedRights4.send_videos = true;
        }
        if (tL_chatBannedRights3.send_audios) {
            tL_chatBannedRights4.send_audios = true;
        }
        if (tL_chatBannedRights3.send_docs) {
            tL_chatBannedRights4.send_docs = true;
        }
        if (tL_chatBannedRights3.send_voices) {
            tL_chatBannedRights4.send_voices = true;
        }
        if (tL_chatBannedRights3.send_roundvideos) {
            tL_chatBannedRights4.send_roundvideos = true;
        }
        if (tL_chatBannedRights3.send_plain) {
            tL_chatBannedRights4.send_plain = true;
        }
        if (tL_chatBannedRights3.send_reactions) {
            tL_chatBannedRights4.send_reactions = true;
        }
        mk7.w1(this.a);
        this.c2 = new xh3(this, 0, arrayList2);
        this.d2 = new xh3(this, 1, arrayList2);
        byte b2 = 3;
        this.e2 = new xh3(this, 3, arrayList2);
        boolean z2 = arrayList2.size() == 1;
        this.t2 = z2;
        this.b2 = qe2.p0(bxbVar);
        if (bxbVar.linked_community_id != 0) {
            this.T1 = mk7.w1(this.a).O0(Long.valueOf(bxbVar.linked_community_id));
        }
        if (qe2.y(2, this.T1) && qe2.y(27, this.T1) && z2) {
            long d = gj3.d((TLObject) arrayList2.get(0));
            this.k2 = d;
            mk7 w1 = mk7.w1(this.a);
            long j2 = this.T1.id;
            qh3 qh3Var = new qh3(this, b);
            mvd mvdVar = new mvd();
            mvdVar.community = w1.j1(j2);
            mvdVar.participant = w1.n1(d);
            w1.getConnectionsManager().sendRequestTyped(mvdVar, new lc((byte) 0), new fh7(w1, qh3Var, b2));
        }
        if (qe2.w(2, bxbVar)) {
            this.g2 = new boolean[arrayList2.size()];
            int i4 = 0;
            while (i4 < arrayList2.size()) {
                TLRPC.ChannelParticipant channelParticipant = i4 < channelParticipantArr.length ? channelParticipantArr[i4] : null;
                if ((bxbVar.creator || (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(channelParticipant instanceof TLRPC.TL_channelParticipantCreator))) && (!(channelParticipant instanceof TLRPC.TL_channelParticipantBanned) || (tL_chatBannedRights2 = channelParticipant.banned_rights) == null || !tL_chatBannedRights2.view_messages)) {
                    this.g2[i4] = true;
                }
                i4++;
            }
            this.h2 = new boolean[arrayList2.size()];
            TLRPC.TL_chatBannedRights tL_chatBannedRights5 = this.p2;
            if (!tL_chatBannedRights5.send_messages || !tL_chatBannedRights5.send_media || !tL_chatBannedRights5.send_stickers || !tL_chatBannedRights5.send_gifs || !tL_chatBannedRights5.send_games || !tL_chatBannedRights5.send_inline || !tL_chatBannedRights5.embed_links || !tL_chatBannedRights5.send_polls || !tL_chatBannedRights5.send_reactions || !tL_chatBannedRights5.change_info || !tL_chatBannedRights5.invite_users || !tL_chatBannedRights5.pin_messages || ((!tL_chatBannedRights5.manage_topics && this.U1) || !tL_chatBannedRights5.send_photos || !tL_chatBannedRights5.send_videos || !tL_chatBannedRights5.send_roundvideos || !tL_chatBannedRights5.send_audios || !tL_chatBannedRights5.send_voices || !tL_chatBannedRights5.send_docs || !tL_chatBannedRights5.send_plain)) {
                int i5 = 0;
                while (i5 < arrayList2.size()) {
                    TLRPC.ChannelParticipant channelParticipant2 = i5 < channelParticipantArr.length ? channelParticipantArr[i5] : null;
                    if (!(arrayList2.get(i5) instanceof bxb)) {
                        if ((channelParticipant2 instanceof TLRPC.TL_channelParticipantBanned) && (tL_chatBannedRights = channelParticipant2.banned_rights) != null) {
                            TLRPC.TL_chatBannedRights tL_chatBannedRights6 = this.p2;
                            if (!tL_chatBannedRights.send_stickers) {
                            }
                            if (!tL_chatBannedRights.send_gifs) {
                            }
                            if (!tL_chatBannedRights.send_games) {
                            }
                            if (!tL_chatBannedRights.send_inline) {
                            }
                            if (!tL_chatBannedRights.embed_links) {
                                if (!tL_chatBannedRights.send_plain) {
                                    if (!tL_chatBannedRights6.embed_links) {
                                    }
                                }
                            }
                            if (!tL_chatBannedRights.send_polls) {
                            }
                            if (!tL_chatBannedRights.send_reactions) {
                            }
                            if (!tL_chatBannedRights.change_info) {
                            }
                            if (!tL_chatBannedRights.invite_users) {
                            }
                            if (!tL_chatBannedRights.pin_messages) {
                            }
                            if (!tL_chatBannedRights.manage_topics) {
                                if (!tL_chatBannedRights6.manage_topics) {
                                }
                            }
                            if (!tL_chatBannedRights.send_photos) {
                            }
                            if (!tL_chatBannedRights.send_videos) {
                            }
                            if (!tL_chatBannedRights.send_roundvideos) {
                            }
                            if (!tL_chatBannedRights.send_audios) {
                            }
                            if (!tL_chatBannedRights.send_voices) {
                            }
                            if (!tL_chatBannedRights.send_docs) {
                            }
                            if (!tL_chatBannedRights.send_plain) {
                                if (tL_chatBannedRights6.send_plain) {
                                }
                            }
                        }
                        if (this.g2[i5]) {
                            this.h2[i5] = true;
                            this.i2 = true;
                        }
                    }
                    i5++;
                }
            }
            this.r2 = (ArrayList) DesugarArrays.stream(channelParticipantArr).map(new v10((byte) 7)).collect(Collectors.toCollection(new ln1((byte) 0)));
            xh3 xh3Var = new xh3(this, 2, arrayList2);
            this.f2 = xh3Var;
            boolean[] zArr = this.g2;
            if (xh3Var.g != 0) {
                xh3Var.e = zArr;
                xh3Var.h();
                xh3Var.i();
            }
        } else {
            this.f2 = new xh3(this, 2, new ArrayList(0));
        }
        this.R1.O(false);
        this.n1.setTitle(F0());
    }

    @Override // d01
    public final boolean A0(View view, float f, float f2) {
        return !(view instanceof gn2);
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, this.q1.getClassGuid(), true, new qh3(this, (byte) 0), this.K0);
        this.R1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        boolean[] zArr;
        if (this.u2) {
            return this.w2 ? fj6.M0(2131751446, null) : this.x2 ? fj6.M0(2131751428, null) : fj6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.V1;
        iArr[0] = arrayList != null ? arrayList.size() : 0;
        int[] iArr2 = this.m2;
        if (iArr2 != null && this.o2) {
            if (!this.t2) {
                int i = 0;
                while (true) {
                    xh3 xh3Var = this.d2;
                    if (i >= xh3Var.g) {
                        break;
                    }
                    if (xh3Var.d[i] && ((zArr = xh3Var.e) == null || zArr[i])) {
                        iArr[0] = iArr[0] + this.m2[i];
                    }
                    i++;
                }
            } else if (this.w2) {
                for (int i2 : iArr2) {
                    iArr[0] = iArr[0] + i2;
                }
            }
        }
        return fj6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean U0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.p2;
        return tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions;
    }

    public final void V0(ArrayList arrayList, xh3 xh3Var) {
        boolean e = xh3Var.e();
        int i = xh3Var.g;
        byte b = xh3Var.a;
        if (e) {
            boolean d = xh3Var.d();
            String str = xh3Var.b;
            if (!d) {
                v6f A = v6f.A(b, str);
                A.N(xh3Var.i > 0);
                arrayList.add(A);
                return;
            }
            int i2 = xh3Var.i;
            if (i2 <= 0) {
                i2 = xh3Var.e != null ? xh3Var.h : i;
            }
            String valueOf = String.valueOf(i2);
            v6f v6fVar = new v6f(36);
            v6fVar.d = b;
            v6fVar.m = str;
            v6fVar.p = valueOf;
            v6fVar.N(xh3Var.i > 0);
            v6fVar.f = xh3Var.f;
            v6fVar.E = new hd1((Object) this, (Object) xh3Var, (byte) 29);
            arrayList.add(v6fVar);
            if (xh3Var.f) {
                return;
            }
            for (int i3 = 0; i3 < i; i3++) {
                boolean[] zArr = xh3Var.e;
                if (zArr == null || zArr[i3]) {
                    TLObject tLObject = (TLObject) xh3Var.c.get(i3);
                    v6f v6fVar2 = new v6f(37);
                    v6fVar2.d = (b << 24) | i3;
                    v6fVar2.H = tLObject;
                    v6fVar2.N(xh3Var.d[i3]);
                    v6fVar2.i = 1;
                    arrayList.add(v6fVar2);
                }
            }
        }
    }

    public final /* synthetic */ void W0(TLObject tLObject, g8c g8cVar, int i, int[] iArr) {
        if (tLObject instanceof jfd) {
            this.m2[i] = ((jfd) tLObject).count - ((int) Collection.-EL.stream(this.V1).filter(new kn1(g8cVar, (byte) 2)).count());
        }
        int i2 = iArr[0] - 1;
        iArr[0] = i2;
        if (i2 == 0) {
            this.n2 = false;
            this.o2 = true;
            T0();
        }
    }

    public final void X0() {
        if (this.o2) {
            T0();
            return;
        }
        if (this.n2) {
            return;
        }
        this.n2 = true;
        xh3 xh3Var = this.d2;
        int i = xh3Var.g;
        this.m2 = new int[i];
        int[] iArr = {i};
        for (int i2 = 0; i2 < xh3Var.g; i2++) {
            k5e k5eVar = new k5e();
            k5eVar.peer = mk7.o1(this.S1);
            k5eVar.q = "";
            g8c r1 = mk7.r1((TLObject) xh3Var.c.get(i2));
            k5eVar.from_id = r1;
            k5eVar.flags |= 1;
            k5eVar.filter = new tic((byte) 2);
            k5eVar.limit = 1;
            ConnectionsManager.getInstance(this.a).sendRequest(k5eVar, new vi((Object) this, (Object) r1, i2, (Object) iArr, (byte) 3));
        }
    }

    public final void Y0() {
        boolean z = this.a2;
        xh3 xh3Var = this.f2;
        if (z && xh3Var.e()) {
            this.y2 = xh3Var.i > 0;
        }
        if (this.a2 && xh3Var.e() && xh3Var.i == 0) {
            xh3Var.f();
        } else if (!this.a2 && xh3Var.e()) {
            if (this.y2 != (xh3Var.i > 0)) {
                xh3Var.f();
            }
        }
        if (this.a2 || !xh3Var.e()) {
            return;
        }
        this.y2 = xh3Var.i > 0;
    }

    @Override // dz0
    public final void Z() {
        Rect rect = nm.Q;
        ch9 ch9Var = this.m1;
        rect.set(0, 0, ch9Var.getMeasuredWidth(), ch9Var.getMeasuredHeight() - nm.M(34.0f));
        ch9Var.setClipBounds(rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z0(boolean z) {
        final byte b;
        xh3 xh3Var;
        final byte b2;
        boolean[] zArr;
        t9d t9dVar;
        int i;
        boolean z2;
        String str;
        byte b3 = 6;
        long j = this.k2;
        boolean z3 = true;
        byte b4 = 0;
        if (z && this.j2 && (t9dVar = this.l2) != null && !t9dVar.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            ule uleVar = this.K0;
            int i2 = this.a;
            ArrayList<Long> arrayList = this.l2.creator_chat_ids;
            sh3 sh3Var = new sh3(this, b3);
            rh3 rh3Var = new rh3(this, b4);
            Pattern pattern = qk.a;
            LinearLayout j2 = y69.j(context, 1);
            ze[] zeVarArr = new ze[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
            String M0 = fj6.M0(2131751878, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = nm.X2(fj6.G(arrayList.size(), "CommunityBanWarningMessage", gj3.r(i2, j)));
            alertDialog$Builder.j(fj6.M0(2131753683, null), new l0(rh3Var, (byte) 15));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            alertDialog$Builder.n(j2);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Long l = arrayList.get(i3);
                i3++;
                Long l2 = l;
                ze zeVar2 = zeVar;
                long longValue = l2.longValue();
                bxb O0 = mk7.w1(i2).O0(l2);
                dxb P0 = mk7.w1(i2).P0(longValue);
                if (O0 == null) {
                    zeVar = zeVar2;
                } else {
                    v91 v91Var = new v91(uleVar, context, z3);
                    ((TextView) v91Var.c).setText(gj3.l(O0));
                    TextView textView = (TextView) v91Var.d;
                    if (P0 != null) {
                        i = size;
                        z2 = 0;
                        str = fj6.G(P0.participants_count, "Members", new Object[0]);
                    } else {
                        i = size;
                        z2 = 0;
                        str = null;
                    }
                    textView.setText(str);
                    ((cg0) v91Var.b).g(O0, new sd0(O0));
                    v91Var.setBackground(yle.L0(z2));
                    v91Var.setOnClickListener(new uh(zeVarArr, sh3Var, longValue, (byte) 0));
                    j2.addView(v91Var, euh.o(-1, -2));
                    zeVar = zeVar2;
                    b4 = z2;
                    z3 = true;
                    size = i;
                }
            }
            ze zeVar3 = zeVar;
            zeVarArr[b4] = zeVar3;
            zeVar3.show();
            TextView textView2 = (TextView) zeVar3.d(-1);
            if (textView2 != null) {
                ane.X(textView2, yle.k7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.Z1;
        if (runnable != null) {
            runnable.run();
        }
        xh3 xh3Var2 = this.c2;
        int i4 = xh3Var2.i;
        String G = i4 > 0 ? fj6.G(i4, "UsersReported", new Object[0]) : "";
        xh3 xh3Var3 = this.f2;
        if (xh3Var3.i > 0) {
            if (!TextUtils.isEmpty(G)) {
                G = G.concat("\n");
            }
            boolean z4 = this.a2;
            int i5 = xh3Var3.i;
            G = z4 ? G.concat(fj6.G(i5, "UsersRestricted", new Object[0])) : G.concat(fj6.G(i5, "UsersBanned", new Object[0]));
        }
        boolean z5 = this.u2;
        boolean z6 = z5 && !this.w2;
        int i6 = xh3Var3.i > 0 ? R.raw.ic_admin : R.raw.contact_check;
        boolean isEmpty = TextUtils.isEmpty(G);
        e eVar = this.q1;
        if (isEmpty) {
            eu2.v(null, z6 ? 2131745912 : 2131748061, v41.b0(eVar), i6, 36);
        } else {
            v41.b0(eVar).I(i6, fj6.M0(z6 ? 2131745912 : 2131748061, null), G).j();
        }
        if (j == 0 || !this.j2) {
            b = 0;
        } else {
            mk7 w1 = mk7.w1(this.a);
            long j3 = this.T1.id;
            b = 0;
            lr0 lr0Var = new lr0(b);
            qvd qvdVar = new qvd();
            qvdVar.community = w1.j1(j3);
            qvdVar.participant = w1.n1(j);
            qvdVar.unban = false;
            w1.getConnectionsManager().sendRequestTyped(qvdVar, new lc((byte) 0), new j00(w1, j3, lr0Var));
        }
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: th3
            public final /* synthetic */ yh3 b;

            {
                this.b = this;
            }

            public final /* synthetic */ Predicate and(Predicate predicate) {
                byte b5 = b;
                return Predicate$-CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                byte b5 = b;
                return Predicate$-CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                byte b5 = b;
                return Predicate$-CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                byte b5 = b;
                yh3 yh3Var = this.b;
                dc7 dc7Var = (dc7) obj;
                switch (b5) {
                    case 0:
                        long j4 = yh3Var.W1;
                        ukc ukcVar = dc7Var.k.peer_id;
                        if ((ukcVar != null && ukcVar.chat_id != (-j4)) || j4 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        ukc ukcVar2 = dc7Var.k.peer_id;
                        if (ukcVar2 != null) {
                            long j5 = ukcVar2.chat_id;
                            long j6 = yh3Var.W1;
                            if (j5 == (-j6) && j6 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        ukc ukcVar3 = dc7Var.k.peer_id;
                        if (ukcVar3 != null && ukcVar3.chat_id != (-yh3Var.W1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new v10((byte) 6)).collect(Collectors.toCollection(new ln1(b)));
        final byte b5 = 1;
        ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: th3
            public final /* synthetic */ yh3 b;

            {
                this.b = this;
            }

            public final /* synthetic */ Predicate and(Predicate predicate) {
                byte b52 = b5;
                return Predicate$-CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                byte b52 = b5;
                return Predicate$-CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                byte b52 = b5;
                return Predicate$-CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                byte b52 = b5;
                yh3 yh3Var = this.b;
                dc7 dc7Var = (dc7) obj;
                switch (b52) {
                    case 0:
                        long j4 = yh3Var.W1;
                        ukc ukcVar = dc7Var.k.peer_id;
                        if ((ukcVar != null && ukcVar.chat_id != (-j4)) || j4 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        ukc ukcVar2 = dc7Var.k.peer_id;
                        if (ukcVar2 != null) {
                            long j5 = ukcVar2.chat_id;
                            long j6 = yh3Var.W1;
                            if (j5 == (-j6) && j6 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        ukc ukcVar3 = dc7Var.k.peer_id;
                        if (ukcVar3 != null && ukcVar3.chat_id != (-yh3Var.W1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new v10((byte) 6)).collect(Collectors.toCollection(new ln1((byte) 0)));
        bxb bxbVar = this.S1;
        xh3 xh3Var4 = this.d2;
        if (z5) {
            if (!this.x2) {
                xh3Var4.b(new fw2(this, arrayList3, arrayList4, (byte) 6));
            }
            xh3Var = xh3Var4;
        } else {
            if (arrayList3.isEmpty()) {
                xh3Var = xh3Var4;
            } else {
                xh3Var = xh3Var4;
                mk7.w1(this.a).X(arrayList3, null, null, -bxbVar.id, this.X1, false, this.Y1);
            }
            if (!arrayList4.isEmpty()) {
                mk7.w1(this.a).X(arrayList4, null, null, this.W1, this.X1, true, this.Y1);
            }
        }
        xh3Var3.c(new sh3(this, (byte) 3));
        int i7 = 0;
        while (true) {
            b2 = 2;
            if (i7 >= xh3Var2.g) {
                break;
            }
            if (xh3Var2.d[i7] && ((zArr = xh3Var2.e) == null || zArr[i7])) {
                TLObject tLObject = (TLObject) xh3Var2.c.get(i7);
                if (z5) {
                    int size2 = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        int intValue = ((Integer) obj).intValue();
                        v4e v4eVar = new v4e();
                        v4eVar.peer = mk7.o1(bxbVar);
                        v4eVar.id = intValue;
                        v4eVar.reaction_peer = mk7.r1(tLObject);
                        ConnectionsManager.getInstance(this.a).sendRequest(v4eVar, null);
                    }
                } else {
                    ArrayList<Integer> arrayList5 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: th3
                        public final /* synthetic */ yh3 b;

                        {
                            this.b = this;
                        }

                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            byte b52 = b2;
                            return Predicate$-CC.$default$and(this, predicate);
                        }

                        public final /* synthetic */ Predicate negate() {
                            byte b52 = b2;
                            return Predicate$-CC.$default$negate(this);
                        }

                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            byte b52 = b2;
                            return Predicate$-CC.$default$or(this, predicate);
                        }

                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj2) {
                            byte b52 = b2;
                            yh3 yh3Var = this.b;
                            dc7 dc7Var = (dc7) obj2;
                            switch (b52) {
                                case 0:
                                    long j4 = yh3Var.W1;
                                    ukc ukcVar = dc7Var.k.peer_id;
                                    if ((ukcVar != null && ukcVar.chat_id != (-j4)) || j4 == 0) {
                                        break;
                                    }
                                    break;
                                case 1:
                                    ukc ukcVar2 = dc7Var.k.peer_id;
                                    if (ukcVar2 != null) {
                                        long j5 = ukcVar2.chat_id;
                                        long j6 = yh3Var.W1;
                                        if (j5 == (-j6) && j6 != 0) {
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    ukc ukcVar3 = dc7Var.k.peer_id;
                                    if (ukcVar3 != null && ukcVar3.chat_id != (-yh3Var.W1)) {
                                        break;
                                    }
                                    break;
                            }
                            return true;
                        }
                    }).filter(new kn1(tLObject, (byte) 1)).map(new v10((byte) 6)).collect(Collectors.toCollection(new ln1((byte) 0)));
                    dud dudVar = new dud();
                    dudVar.id = new ArrayList<>();
                    dudVar.channel = mk7.k1(bxbVar);
                    if (tLObject instanceof k2d) {
                        dudVar.participant = mk7.q1((k2d) tLObject);
                    } else if (tLObject instanceof bxb) {
                        dudVar.participant = mk7.o1((bxb) tLObject);
                    }
                    dudVar.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(dudVar, null);
                }
            }
            i7++;
        }
        if (this.t2) {
            xh3Var.b(new sh3(this, (byte) 0));
        } else {
            xh3Var.c(new sh3(this, (byte) 1));
            this.e2.c(new sh3(this, b2));
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        SharedPreferences.Editor edit = mk7.w1(this.a).d4.edit();
        edit.putBoolean("delete_report", this.c2.a());
        edit.putBoolean("delete_deleteAll", this.d2.a());
        edit.putBoolean("delete_ban", !this.a2 && this.f2.a());
        edit.apply();
        super.dismiss();
    }

    @Override // dz0
    public final void m0() {
        super.m0();
        int u0 = yle.u0(yle.U6, this.K0);
        if (u0 != this.A2) {
            this.A2 = u0;
            p0(u0);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        o41.e();
    }
}
