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
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wj3 extends k01 {
    public int A2;
    public ksc R1;
    public final TLRPC.Chat S1;
    public final TLRPC.Chat T1;
    public final boolean U1;
    public final ArrayList V1;
    public final long W1;
    public final int X1;
    public final int Y1;
    public final Runnable Z1;
    public boolean a2;
    public final boolean b2;
    public final vj3 c2;
    public final vj3 d2;
    public final vj3 e2;
    public final vj3 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public final boolean i2;
    public boolean j2;
    public final long k2;
    public TL_communities.ParticipantJoinedChats l2;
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

    /* JADX WARN: Code restructure failed: missing block: B:167:0x02c3, code lost:
    
        if (r7.send_stickers == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02cb, code lost:
    
        if (r7.send_gifs == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02d3, code lost:
    
        if (r7.send_games == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02db, code lost:
    
        if (r7.send_inline == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x02eb, code lost:
    
        if (r7.send_plain == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02f3, code lost:
    
        if (r7.send_polls == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02fb, code lost:
    
        if (r7.send_reactions == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0303, code lost:
    
        if (r7.change_info == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x030b, code lost:
    
        if (r7.invite_users == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0313, code lost:
    
        if (r7.pin_messages == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x031f, code lost:
    
        if (r19.U1 != false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0327, code lost:
    
        if (r7.send_photos == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x032f, code lost:
    
        if (r7.send_videos == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0337, code lost:
    
        if (r7.send_roundvideos == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x033f, code lost:
    
        if (r7.send_audios == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0347, code lost:
    
        if (r7.send_voices == false) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x034f, code lost:
    
        if (r7.send_docs == false) goto L234;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wj3(e eVar, TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, TLRPC.ChannelParticipant[] channelParticipantArr, long j, int i, int i2, boolean z, Runnable runnable) {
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
        n0(j6c.u0(j6c.U6, this.K0));
        this.w1 = true;
        D();
        this.H1 = true;
        this.u2 = z;
        bn9 bn9Var = this.m1;
        int i3 = this.v0;
        bn9Var.setPadding(i3, this.z1, i3, cm.M(63.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new rj3(this, (byte) 4));
        this.H1 = true;
        uj3 uj3Var = new uj3(this);
        uj3Var.m = false;
        uj3Var.C = false;
        uj3Var.o(i83.h);
        uj3Var.n(350L);
        this.m1.setItemAnimator(uj3Var);
        this.m1.y1();
        f71 f71Var = new f71(this.K0, getContext(), true);
        f71Var.f();
        f71Var.setText(on6.M0(2131751472, null));
        f71Var.setOnClickListener(new o91(this, (byte) 29));
        this.b.addView(f71Var, zdf.f(48.0f, -1, 87, cm.M(10.0f) + this.v0, 0, cm.M(10.0f) + this.v0, cm.M(10.0f)));
        this.S1 = chat;
        this.U1 = dg2.c0(chat);
        this.V1 = arrayList;
        this.W1 = j;
        this.X1 = i;
        this.Y1 = i2;
        this.Z1 = runnable;
        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = chat.default_banned_rights;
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
        ep7.s1(this.a);
        this.c2 = new vj3(this, 0, arrayList2);
        this.d2 = new vj3(this, 1, arrayList2);
        this.e2 = new vj3(this, 3, arrayList2);
        boolean z2 = arrayList2.size() == 1;
        this.t2 = z2;
        this.b2 = dg2.p0(chat);
        if (chat.linked_community_id != 0) {
            this.T1 = ep7.s1(this.a).M0(Long.valueOf(chat.linked_community_id));
        }
        if (dg2.y(2, this.T1) && dg2.y(27, this.T1) && z2) {
            long d = gl3.d((TLObject) arrayList2.get(0));
            this.k2 = d;
            ep7 s1 = ep7.s1(this.a);
            long j2 = this.T1.id;
            pj3 pj3Var = new pj3(this, b);
            TL_communities.TL_communities_getParticipantJoinedChats tL_communities_getParticipantJoinedChats = new TL_communities.TL_communities_getParticipantJoinedChats();
            tL_communities_getParticipantJoinedChats.community = s1.h1(j2);
            tL_communities_getParticipantJoinedChats.participant = s1.j1(d);
            s1.getConnectionsManager().sendRequestTyped(tL_communities_getParticipantJoinedChats, new tc((byte) 0), new tm7(s1, pj3Var, b));
        }
        if (dg2.w(2, chat)) {
            this.g2 = new boolean[arrayList2.size()];
            int i4 = 0;
            while (i4 < arrayList2.size()) {
                TLRPC.ChannelParticipant channelParticipant = i4 < channelParticipantArr.length ? channelParticipantArr[i4] : null;
                if ((chat.creator || (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(channelParticipant instanceof TLRPC.TL_channelParticipantCreator))) && (!(channelParticipant instanceof TLRPC.TL_channelParticipantBanned) || (tL_chatBannedRights2 = channelParticipant.banned_rights) == null || !tL_chatBannedRights2.view_messages)) {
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
                    if (!(arrayList2.get(i5) instanceof TLRPC.Chat)) {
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
            this.r2 = (ArrayList) DesugarArrays.stream(channelParticipantArr).map(new m10((byte) 7)).collect(Collectors.toCollection(new co1((byte) 0)));
            vj3 vj3Var = new vj3(this, 2, arrayList2);
            this.f2 = vj3Var;
            boolean[] zArr = this.g2;
            if (vj3Var.g != 0) {
                vj3Var.e = zArr;
                vj3Var.h();
                vj3Var.i();
            }
        } else {
            this.f2 = new vj3(this, 2, new ArrayList(0));
        }
        this.R1.O(false);
        this.n1.setTitle(E0());
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, this.q1.getClassGuid(), true, new pj3(this, (byte) 0), this.K0);
        this.R1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override // k01
    public final CharSequence E0() {
        boolean[] zArr;
        if (this.u2) {
            return this.w2 ? on6.M0(2131751482, null) : this.x2 ? on6.M0(2131751464, null) : on6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.V1;
        iArr[0] = arrayList != null ? arrayList.size() : 0;
        int[] iArr2 = this.m2;
        if (iArr2 != null && this.o2) {
            if (!this.t2) {
                int i = 0;
                while (true) {
                    vj3 vj3Var = this.d2;
                    if (i >= vj3Var.g) {
                        break;
                    }
                    if (vj3Var.d[i] && ((zArr = vj3Var.e) == null || zArr[i])) {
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
        return on6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean T0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.p2;
        return tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions;
    }

    public final void U0(ArrayList arrayList, vj3 vj3Var) {
        boolean e = vj3Var.e();
        int i = vj3Var.g;
        byte b = vj3Var.a;
        if (e) {
            boolean d = vj3Var.d();
            String str = vj3Var.b;
            if (!d) {
                zqc A = zqc.A(b, str);
                A.N(vj3Var.i > 0);
                arrayList.add(A);
                return;
            }
            int i2 = vj3Var.i;
            if (i2 <= 0) {
                i2 = vj3Var.e != null ? vj3Var.h : i;
            }
            String valueOf = String.valueOf(i2);
            zqc zqcVar = new zqc(36);
            zqcVar.d = b;
            zqcVar.m = str;
            zqcVar.p = valueOf;
            zqcVar.N(vj3Var.i > 0);
            zqcVar.f = vj3Var.f;
            zqcVar.E = new wd1((Object) this, (Object) vj3Var, (byte) 29);
            arrayList.add(zqcVar);
            if (vj3Var.f) {
                return;
            }
            for (int i3 = 0; i3 < i; i3++) {
                boolean[] zArr = vj3Var.e;
                if (zArr == null || zArr[i3]) {
                    TLObject tLObject = (TLObject) vj3Var.c.get(i3);
                    zqc zqcVar2 = new zqc(37);
                    zqcVar2.d = (b << 24) | i3;
                    zqcVar2.H = tLObject;
                    zqcVar2.N(vj3Var.d[i3]);
                    zqcVar2.i = 1;
                    arrayList.add(zqcVar2);
                }
            }
        }
    }

    public final /* synthetic */ void V0(TLObject tLObject, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        byte b = 1;
        if (tLObject instanceof TLRPC.TL_messages_channelMessages) {
            this.m2[i] = ((TLRPC.TL_messages_channelMessages) tLObject).count - ((int) Collection.-EL.stream(this.V1).filter(new bo1(inputPeer, b)).count());
        }
        int i2 = iArr[0] - 1;
        iArr[0] = i2;
        if (i2 == 0) {
            this.n2 = false;
            this.o2 = true;
            S0();
        }
    }

    public final void W0() {
        if (this.o2) {
            S0();
            return;
        }
        if (this.n2) {
            return;
        }
        this.n2 = true;
        vj3 vj3Var = this.d2;
        int i = vj3Var.g;
        this.m2 = new int[i];
        int[] iArr = {i};
        for (int i2 = 0; i2 < vj3Var.g; i2++) {
            TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
            tL_messages_search.peer = ep7.l1(this.S1);
            tL_messages_search.q = "";
            TLRPC.InputPeer k1 = ep7.k1((TLObject) vj3Var.c.get(i2));
            tL_messages_search.from_id = k1;
            tL_messages_search.flags |= 1;
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            tL_messages_search.limit = 1;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_search, new gi((Object) this, (Object) k1, i2, (Object) iArr, (byte) 3));
        }
    }

    @Override // jz0
    public final void X() {
        Rect rect = cm.Q;
        bn9 bn9Var = this.m1;
        rect.set(0, 0, bn9Var.getMeasuredWidth(), bn9Var.getMeasuredHeight() - cm.M(34.0f));
        bn9Var.setClipBounds(rect);
    }

    public final void X0() {
        boolean z = this.a2;
        vj3 vj3Var = this.f2;
        if (z && vj3Var.e()) {
            this.y2 = vj3Var.i > 0;
        }
        if (this.a2 && vj3Var.e() && vj3Var.i == 0) {
            vj3Var.f();
        } else if (!this.a2 && vj3Var.e()) {
            if (this.y2 != (vj3Var.i > 0)) {
                vj3Var.f();
            }
        }
        if (this.a2 || !vj3Var.e()) {
            return;
        }
        this.y2 = vj3Var.i > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y0(boolean z) {
        final byte b;
        vj3 vj3Var;
        final byte b2;
        boolean[] zArr;
        TL_communities.ParticipantJoinedChats participantJoinedChats;
        int i;
        boolean z2;
        String str;
        byte b3 = 6;
        long j = this.k2;
        boolean z3 = true;
        byte b4 = 0;
        if (z && this.j2 && (participantJoinedChats = this.l2) != null && !participantJoinedChats.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            f6c f6cVar = this.K0;
            int i2 = this.a;
            ArrayList<Long> arrayList = this.l2.creator_chat_ids;
            rj3 rj3Var = new rj3(this, b3);
            qj3 qj3Var = new qj3(this, b4);
            Pattern pattern = ek.a;
            LinearLayout k = le9.k(context, 1);
            ee[] eeVarArr = new ee[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
            String M0 = on6.M0(2131751914, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = cm.V2(on6.G(arrayList.size(), "CommunityBanWarningMessage", gl3.r(i2, j)));
            alertDialog$Builder.j(on6.M0(2131753715, null), new l0(qj3Var, (byte) 13));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            alertDialog$Builder.n(k);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Long l = arrayList.get(i3);
                i3++;
                Long l2 = l;
                ee eeVar2 = eeVar;
                long longValue = l2.longValue();
                TLRPC.Chat M02 = ep7.s1(i2).M0(l2);
                TLRPC.ChatFull N0 = ep7.s1(i2).N0(longValue);
                if (M02 == null) {
                    eeVar = eeVar2;
                } else {
                    ga1 ga1Var = new ga1(f6cVar, context, z3);
                    ((TextView) ga1Var.c).setText(gl3.l(M02));
                    TextView textView = (TextView) ga1Var.d;
                    if (N0 != null) {
                        i = size;
                        z2 = 0;
                        str = on6.G(N0.participants_count, "Members", new Object[0]);
                    } else {
                        i = size;
                        z2 = 0;
                        str = null;
                    }
                    textView.setText(str);
                    ((xf0) ga1Var.b).g(M02, new ld0(M02));
                    ga1Var.setBackground(j6c.K0(z2));
                    ga1Var.setOnClickListener(new yg(eeVarArr, rj3Var, longValue, (byte) 0));
                    k.addView(ga1Var, zdf.o(-1, -2));
                    eeVar = eeVar2;
                    b4 = z2;
                    z3 = true;
                    size = i;
                }
            }
            ee eeVar3 = eeVar;
            eeVarArr[b4] = eeVar3;
            eeVar3.show();
            TextView textView2 = (TextView) eeVar3.d(-1);
            if (textView2 != null) {
                m7c.X(textView2, j6c.k7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.Z1;
        if (runnable != null) {
            runnable.run();
        }
        vj3 vj3Var2 = this.c2;
        int i4 = vj3Var2.i;
        String G = i4 > 0 ? on6.G(i4, "UsersReported", new Object[0]) : "";
        vj3 vj3Var3 = this.f2;
        if (vj3Var3.i > 0) {
            if (!TextUtils.isEmpty(G)) {
                G = G.concat("\n");
            }
            boolean z4 = this.a2;
            int i5 = vj3Var3.i;
            G = z4 ? G.concat(on6.G(i5, "UsersRestricted", new Object[0])) : G.concat(on6.G(i5, "UsersBanned", new Object[0]));
        }
        boolean z5 = this.u2;
        boolean z6 = z5 && !this.w2;
        int i6 = vj3Var3.i > 0 ? R.raw.ic_admin : R.raw.contact_check;
        boolean isEmpty = TextUtils.isEmpty(G);
        e eVar = this.q1;
        if (isEmpty) {
            xv2.v(null, z6 ? 2131745987 : 2131748135, d51.b0(eVar), i6, 36);
        } else {
            d51.b0(eVar).I(i6, on6.M0(z6 ? 2131745987 : 2131748135, null), G).j();
        }
        if (j == 0 || !this.j2) {
            b = 0;
        } else {
            ep7 s1 = ep7.s1(this.a);
            long j2 = this.T1.id;
            b = 0;
            or0 or0Var = new or0(b);
            TL_communities.TL_communities_toggleParticipantBanned tL_communities_toggleParticipantBanned = new TL_communities.TL_communities_toggleParticipantBanned();
            tL_communities_toggleParticipantBanned.community = s1.h1(j2);
            tL_communities_toggleParticipantBanned.participant = s1.j1(j);
            tL_communities_toggleParticipantBanned.unban = false;
            s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleParticipantBanned, new tc((byte) 0), new zz(s1, j2, or0Var));
        }
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: sj3
            public final /* synthetic */ wj3 b;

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
                wj3 wj3Var = this.b;
                ug7 ug7Var = (ug7) obj;
                switch (b5) {
                    case 0:
                        long j3 = wj3Var.W1;
                        TLRPC.Peer peer = ug7Var.k.peer_id;
                        if ((peer != null && peer.chat_id != (-j3)) || j3 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        TLRPC.Peer peer2 = ug7Var.k.peer_id;
                        if (peer2 != null) {
                            long j4 = peer2.chat_id;
                            long j5 = wj3Var.W1;
                            if (j4 == (-j5) && j5 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        TLRPC.Peer peer3 = ug7Var.k.peer_id;
                        if (peer3 != null && peer3.chat_id != (-wj3Var.W1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new m10((byte) 6)).collect(Collectors.toCollection(new co1(b)));
        final byte b5 = 1;
        ArrayList arrayList4 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: sj3
            public final /* synthetic */ wj3 b;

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
                wj3 wj3Var = this.b;
                ug7 ug7Var = (ug7) obj;
                switch (b52) {
                    case 0:
                        long j3 = wj3Var.W1;
                        TLRPC.Peer peer = ug7Var.k.peer_id;
                        if ((peer != null && peer.chat_id != (-j3)) || j3 == 0) {
                            break;
                        }
                        break;
                    case 1:
                        TLRPC.Peer peer2 = ug7Var.k.peer_id;
                        if (peer2 != null) {
                            long j4 = peer2.chat_id;
                            long j5 = wj3Var.W1;
                            if (j4 == (-j5) && j5 != 0) {
                                break;
                            }
                        }
                        break;
                    default:
                        TLRPC.Peer peer3 = ug7Var.k.peer_id;
                        if (peer3 != null && peer3.chat_id != (-wj3Var.W1)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        }).map(new m10((byte) 6)).collect(Collectors.toCollection(new co1((byte) 0)));
        TLRPC.Chat chat = this.S1;
        vj3 vj3Var4 = this.d2;
        if (z5) {
            if (!this.x2) {
                vj3Var4.b(new by2(this, arrayList3, arrayList4, b3));
            }
            vj3Var = vj3Var4;
        } else {
            if (arrayList3.isEmpty()) {
                vj3Var = vj3Var4;
            } else {
                vj3Var = vj3Var4;
                ep7.s1(this.a).X(arrayList3, null, null, -chat.id, this.X1, false, this.Y1);
            }
            if (!arrayList4.isEmpty()) {
                ep7.s1(this.a).X(arrayList4, null, null, this.W1, this.X1, true, this.Y1);
            }
        }
        vj3Var3.c(new rj3(this, (byte) 3));
        int i7 = 0;
        while (true) {
            b2 = 2;
            if (i7 >= vj3Var2.g) {
                break;
            }
            if (vj3Var2.d[i7] && ((zArr = vj3Var2.e) == null || zArr[i7])) {
                TLObject tLObject = (TLObject) vj3Var2.c.get(i7);
                ArrayList<Integer> arrayList5 = (ArrayList) Collection.-EL.stream(arrayList2).filter(new Predicate(this) { // from class: sj3
                    public final /* synthetic */ wj3 b;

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
                    public final boolean test(Object obj) {
                        byte b52 = b2;
                        wj3 wj3Var = this.b;
                        ug7 ug7Var = (ug7) obj;
                        switch (b52) {
                            case 0:
                                long j3 = wj3Var.W1;
                                TLRPC.Peer peer = ug7Var.k.peer_id;
                                if ((peer != null && peer.chat_id != (-j3)) || j3 == 0) {
                                    break;
                                }
                                break;
                            case 1:
                                TLRPC.Peer peer2 = ug7Var.k.peer_id;
                                if (peer2 != null) {
                                    long j4 = peer2.chat_id;
                                    long j5 = wj3Var.W1;
                                    if (j4 == (-j5) && j5 != 0) {
                                        break;
                                    }
                                }
                                break;
                            default:
                                TLRPC.Peer peer3 = ug7Var.k.peer_id;
                                if (peer3 != null && peer3.chat_id != (-wj3Var.W1)) {
                                    break;
                                }
                                break;
                        }
                        return true;
                    }
                }).filter(new bo1(tLObject, b2)).map(new m10((byte) 6)).collect(Collectors.toCollection(new co1((byte) 0)));
                if (z5 && (tLObject instanceof TLRPC.User) && arrayList5.size() == 1) {
                    TLRPC.TL_messages_reportReaction tL_messages_reportReaction = new TLRPC.TL_messages_reportReaction();
                    tL_messages_reportReaction.peer = ep7.l1(chat);
                    tL_messages_reportReaction.user_id = ep7.s1(this.a).q1((TLRPC.User) tLObject);
                    tL_messages_reportReaction.id = arrayList5.get(0).intValue();
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_reportReaction, null);
                } else {
                    TLRPC.TL_channels_reportSpam tL_channels_reportSpam = new TLRPC.TL_channels_reportSpam();
                    tL_channels_reportSpam.channel = ep7.i1(chat);
                    if (tLObject instanceof TLRPC.User) {
                        tL_channels_reportSpam.participant = ep7.n1((TLRPC.User) tLObject);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        tL_channels_reportSpam.participant = ep7.l1((TLRPC.Chat) tLObject);
                    }
                    tL_channels_reportSpam.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_reportSpam, null);
                }
            }
            i7++;
        }
        if (this.t2) {
            vj3Var.b(new rj3(this, (byte) 0));
        } else {
            vj3Var.c(new rj3(this, (byte) 1));
            this.e2.c(new rj3(this, b2));
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        SharedPreferences.Editor edit = ep7.s1(this.a).d4.edit();
        edit.putBoolean("delete_report", this.c2.a());
        edit.putBoolean("delete_deleteAll", this.d2.a());
        edit.putBoolean("delete_ban", !this.a2 && this.f2.a());
        edit.apply();
        super.dismiss();
    }

    @Override // jz0
    public final void k0() {
        super.k0();
        int u0 = j6c.u0(j6c.U6, this.K0);
        if (u0 != this.A2) {
            this.A2 = u0;
            n0(u0);
        }
    }

    @Override // jz0, android.app.Dialog
    public final void show() {
        super.show();
        w41.e();
    }

    @Override // k01
    public final boolean y0(View view, float f, float f2) {
        return !(view instanceof ap2);
    }
}
