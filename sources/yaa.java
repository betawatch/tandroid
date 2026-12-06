// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class yaa extends be9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ cba d;

    public yaa(cba cbaVar) {
        this.d = cbaVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        cba cbaVar = this.d;
        bba bbaVar = cbaVar.F;
        int i = 0;
        if (cbaVar.R) {
            arrayList.add(new vaa(0));
            arrayList.add(new vaa(6));
        } else {
            arrayList.add(new vaa(0));
            if (bbaVar != null) {
                qaa qaaVar = bbaVar.s;
                boolean z = bbaVar.j;
                if (bbaVar.b() <= 0 && (z || (!bbaVar.e && !bbaVar.m))) {
                    if (!TextUtils.isEmpty(qaaVar.c)) {
                        arrayList.add(new vaa(7));
                    } else if (z) {
                        arrayList.add(new vaa(5));
                    } else if (bbaVar.a <= 0) {
                        arrayList.add(new vaa(5));
                    } else if (qaaVar.b) {
                        arrayList.add(new vaa(8));
                    } else {
                        arrayList.add(new vaa(10));
                    }
                }
            }
            if (bbaVar != null) {
                ArrayList arrayList2 = bbaVar.g;
                ArrayList arrayList3 = bbaVar.i;
                if (bbaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new vaa((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new vaa((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (bbaVar != null) {
                if (bbaVar.e || bbaVar.m) {
                    if (bbaVar.b() <= 0) {
                        arrayList.add(new vaa(6));
                    } else {
                        arrayList.add(new vaa(4));
                    }
                } else if (bbaVar.k) {
                    arrayList.add(new vaa(11));
                } else {
                    qaa qaaVar2 = bbaVar.s;
                    if (bbaVar.b() < bbaVar.a && TextUtils.isEmpty(qaaVar2.c) && !qaaVar2.b) {
                        arrayList.add(new vaa(12));
                    }
                }
            }
        }
        arrayList.add(new vaa(9));
        f();
    }

    @Override // ie9
    public final int b() {
        return this.c.size();
    }

    @Override // ie9
    public final int d(int i) {
        return ((vaa) this.c.get(i)).a;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        TLRPC.Peer peer;
        TLRPC.Message message;
        long j;
        TLRPC.Chat chat;
        TLRPC.User user;
        String str;
        long j2;
        boolean z;
        float f;
        byte b;
        String str2;
        TLRPC.Message message2;
        if (ef9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            vaa vaaVar = (vaa) arrayList.get(i);
            fa9 fa9Var = (fa9) ef9Var.a;
            TL_stories.StoryView storyView = vaaVar.b;
            TL_stories.StoryReaction storyReaction = vaaVar.c;
            if (storyView != null) {
                if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                    peer = storyView.peer_id;
                } else if (!(storyView instanceof TL_stories.TL_storyViewPublicForward) || (message2 = storyView.message) == null) {
                    peer = new TLRPC.TL_peerUser();
                    peer.user_id = storyView.user_id;
                } else {
                    peer = message2.peer_id;
                }
            } else if (storyReaction != null) {
                peer = storyReaction.peer_id;
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicForward) && (message = storyReaction.message) != null) {
                    peer = message.peer_id;
                }
            } else {
                peer = null;
            }
            long n = ai3.n(peer);
            cba cbaVar = this.d;
            int i2 = cbaVar.w;
            if (n >= 0) {
                user = qh7.s1(i2).X1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-n));
                j = n;
                chat = M0;
                user = null;
            }
            boolean remove = cbaVar.G.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = wb9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        fa9Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        fa9Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        jba jbaVar = cbaVar.E;
                        fa9Var.c(user2, chat, null, false, j3, jbaVar == null ? null : jbaVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((vaa) arrayList.get(i + 1)).a : (byte) -1;
                    fa9Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    fa9Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = wb9.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                fa9Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    jba jbaVar2 = cbaVar.E;
                    fa9Var.c(user3, null, null, z, j4, jbaVar2 == null ? null : jbaVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    fa9Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((vaa) arrayList.get(i + 1)).a : (byte) -1;
            fa9Var.a = b3 == 1 || b3 == b || b3 == 12;
            fa9Var.a(false, cbaVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        cba cbaVar = this.d;
        int i2 = cbaVar.w;
        b83 b83Var = cbaVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new waa(this, cbaVar.getContext(), b2);
                break;
            case 1:
                qa7 qa7Var = fa9.I;
                view = new xaa(i2, b83Var, this, cbaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new waa(this, cbaVar.getContext(), b);
                break;
            case 3:
                view = new en4(cbaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                wn4 wn4Var = new wn4(cbaVar.getContext(), b83Var);
                wn4Var.setIsSingleCell(true);
                wn4Var.setViewType(28);
                wn4Var.x = false;
                view = wn4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                u42 u42Var = new u42(cbaVar.G.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, b83Var, this, cbaVar.getContext());
                hxa hxaVar = u42Var.d;
                if (i == 7) {
                    hxaVar.setVisibility(8);
                    u42Var.setSubtitle(fg6.M0(2131747846, null));
                } else if (i == 8) {
                    hxaVar.setVisibility(8);
                    u42Var.setSubtitle(fg6.M0(2131747901, null));
                } else if (i == 10) {
                    hxaVar.setVisibility(0);
                    hxaVar.setText(fg6.M0(2131745235, null));
                    u42Var.setSubtitle(fg6.M0(2131745237, null));
                } else if (cbaVar.G.j) {
                    hxaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ul.U2(fg6.M0(2131750829, null)));
                    boolean N3 = qh7.s1(i2).N3();
                    db6 db6Var = u42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) ul.P2(fg6.M0(2131750828, null), -1, 0, new lx9(cbaVar, (byte) 20), null));
                        String M0 = fg6.M0(2131748754, null);
                        lx9 lx9Var = new lx9(cbaVar, (byte) 20);
                        ((LinearLayout.LayoutParams) db6Var.getLayoutParams()).topMargin = ul.M(12.0f);
                        TextView textView = new TextView(u42Var.getContext());
                        textView.setText(M0);
                        int i3 = svb.Hi;
                        nvb nvbVar = u42Var.n;
                        qwb.X(textView, i3, nvbVar);
                        textView.setPadding(ul.M(45.0f), ul.M(12.0f), ul.M(45.0f), ul.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(ul.o());
                        textView.setTextSize(1, 15.0f);
                        gy8 gy8Var = new gy8(u42Var.getContext(), (byte) 13);
                        gy8Var.setOnClickListener(new mya(lx9Var, (byte) 9));
                        int M = ul.M(8.0f);
                        int i4 = svb.Di;
                        int w0 = svb.w0(i4, nvbVar);
                        int o = qo2.o(svb.w0(i3, nvbVar), 30);
                        kg0 i0 = svb.i0(M, M, M, M, w0, o, o);
                        mwb M2 = qwb.M(i4);
                        mwb g = qwb.g(i3, 30);
                        gy8Var.setBackground(i0);
                        qwb.j(gy8Var, i0, M2, g, nvbVar);
                        b7f.b(gy8Var, 0.05f, 1.5f);
                        gy8Var.addView(textView);
                        gwb gwbVar = u42Var.a;
                        gwbVar.setClipChildren(false);
                        gwbVar.addView(gy8Var, n0f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    db6Var.setText(spannableStringBuilder);
                } else {
                    hxaVar.setVisibility(0);
                    if (cbaVar.G.f) {
                        hxaVar.setText(fg6.M0(2131747854, null));
                        u42Var.setSubtitle(fg6.M0(2131747852, null));
                    } else {
                        hxaVar.setText(fg6.M0(2131747811, null));
                        u42Var.setSubtitle(fg6.M0(2131747810, null));
                    }
                }
                u42Var.e(false, false);
                view = u42Var;
                break;
            case 6:
                wn4 wn4Var2 = new wn4(cbaVar.getContext(), b83Var);
                wn4Var2.setIsSingleCell(true);
                wn4Var2.setIgnoreHeightCheck(true);
                wn4Var2.setItemsCount(20);
                wn4Var2.setViewType(28);
                wn4Var2.x = false;
                view = wn4Var2;
                break;
            case 11:
            case 12:
                db6 db6Var2 = new db6(cbaVar.getContext(), null);
                db6Var2.setTextSize(1, 13.0f);
                qwb.X(db6Var2, svb.y6, b83Var);
                qwb.G(db6Var2, svb.J6, b83Var);
                int M3 = ul.M(16.0f);
                int M4 = ul.M(21.0f);
                db6Var2.setPadding(M4, M3, M4, M3);
                db6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                db6Var2.setGravity(17);
                db6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    db6Var2.setText(ul.P2(fg6.M0(2131744042, null), -1, 0, new lx9(this, (byte) 19), null));
                } else {
                    db6Var2.setText(fg6.M0(2131745236, null));
                }
                db6Var2.setLayoutParams(new qe9(-1, -2));
                view = db6Var2;
                break;
        }
        return new md9(view);
    }
}
