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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class wca extends fg9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ ada d;

    public wca(ada adaVar) {
        this.d = adaVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        ada adaVar = this.d;
        zca zcaVar = adaVar.F;
        int i = 0;
        if (adaVar.R) {
            arrayList.add(new tca(0));
            arrayList.add(new tca(6));
        } else {
            arrayList.add(new tca(0));
            if (zcaVar != null) {
                oca ocaVar = zcaVar.s;
                boolean z = zcaVar.j;
                if (zcaVar.b() <= 0 && (z || (!zcaVar.e && !zcaVar.m))) {
                    if (!TextUtils.isEmpty(ocaVar.c)) {
                        arrayList.add(new tca(7));
                    } else if (z) {
                        arrayList.add(new tca(5));
                    } else if (zcaVar.a <= 0) {
                        arrayList.add(new tca(5));
                    } else if (ocaVar.b) {
                        arrayList.add(new tca(8));
                    } else {
                        arrayList.add(new tca(10));
                    }
                }
            }
            if (zcaVar != null) {
                ArrayList arrayList2 = zcaVar.g;
                ArrayList arrayList3 = zcaVar.i;
                if (zcaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new tca((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new tca((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (zcaVar != null) {
                if (zcaVar.e || zcaVar.m) {
                    if (zcaVar.b() <= 0) {
                        arrayList.add(new tca(6));
                    } else {
                        arrayList.add(new tca(4));
                    }
                } else if (zcaVar.k) {
                    arrayList.add(new tca(11));
                } else {
                    oca ocaVar2 = zcaVar.s;
                    if (zcaVar.b() < zcaVar.a && TextUtils.isEmpty(ocaVar2.c) && !ocaVar2.b) {
                        arrayList.add(new tca(12));
                    }
                }
            }
        }
        arrayList.add(new tca(9));
        f();
    }

    @Override // lg9
    public final int b() {
        return this.c.size();
    }

    @Override // lg9
    public final int d(int i) {
        return ((tca) this.c.get(i)).a;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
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
        if (hh9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            tca tcaVar = (tca) arrayList.get(i);
            ic9 ic9Var = (ic9) hh9Var.a;
            TL_stories.StoryView storyView = tcaVar.b;
            TL_stories.StoryReaction storyReaction = tcaVar.c;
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
            long n = si3.n(peer);
            ada adaVar = this.d;
            int i2 = adaVar.w;
            if (n >= 0) {
                user = oj7.s1(i2).X1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-n));
                j = n;
                chat = M0;
                user = null;
            }
            boolean remove = adaVar.G.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = ae9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        ic9Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        ic9Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        gda gdaVar = adaVar.E;
                        ic9Var.c(user2, chat, null, false, j3, gdaVar == null ? null : gdaVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((tca) arrayList.get(i + 1)).a : (byte) -1;
                    ic9Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    ic9Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = ae9.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                ic9Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    gda gdaVar2 = adaVar.E;
                    ic9Var.c(user3, null, null, z, j4, gdaVar2 == null ? null : gdaVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    ic9Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((tca) arrayList.get(i + 1)).a : (byte) -1;
            ic9Var.a = b3 == 1 || b3 == b || b3 == 12;
            ic9Var.a(false, adaVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        ada adaVar = this.d;
        int i2 = adaVar.w;
        s83 s83Var = adaVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new uca(this, adaVar.getContext(), b2);
                break;
            case 1:
                kc7 kc7Var = ic9.I;
                view = new vca(i2, s83Var, this, adaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new uca(this, adaVar.getContext(), b);
                break;
            case 3:
                view = new yn4(adaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                ro4 ro4Var = new ro4(adaVar.getContext(), s83Var);
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(28);
                ro4Var.x = false;
                view = ro4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                u42 u42Var = new u42(adaVar.G.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, s83Var, this, adaVar.getContext());
                nza nzaVar = u42Var.d;
                if (i == 7) {
                    nzaVar.setVisibility(8);
                    u42Var.setSubtitle(ki6.M0(2131747813, null));
                } else if (i == 8) {
                    nzaVar.setVisibility(8);
                    u42Var.setSubtitle(ki6.M0(2131747868, null));
                } else if (i == 10) {
                    nzaVar.setVisibility(0);
                    nzaVar.setText(ki6.M0(2131745196, null));
                    u42Var.setSubtitle(ki6.M0(2131745198, null));
                } else if (adaVar.G.j) {
                    nzaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.V2(ki6.M0(2131750830, null)));
                    boolean N3 = oj7.s1(i2).N3();
                    id6 id6Var = u42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) bm.Q2(ki6.M0(2131750829, null), -1, 0, new du9(adaVar, (byte) 28), null));
                        String M0 = ki6.M0(2131748728, null);
                        du9 du9Var = new du9(adaVar, (byte) 28);
                        ((LinearLayout.LayoutParams) id6Var.getLayoutParams()).topMargin = bm.M(12.0f);
                        TextView textView = new TextView(u42Var.getContext());
                        textView.setText(M0);
                        int i3 = gyb.Bi;
                        cyb cybVar = u42Var.n;
                        izb.X(textView, i3, cybVar);
                        textView.setPadding(bm.M(45.0f), bm.M(12.0f), bm.M(45.0f), bm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 15.0f);
                        m09 m09Var = new m09(u42Var.getContext(), (byte) 13);
                        m09Var.setOnClickListener(new pra(du9Var, (byte) 13));
                        int M = bm.M(8.0f);
                        int i4 = gyb.xi;
                        int u0 = gyb.u0(i4, cybVar);
                        int o = hp2.o(gyb.u0(i3, cybVar), 30);
                        zv9 g0 = gyb.g0(M, M, M, M, u0, o, o);
                        ezb M2 = izb.M(i4);
                        ezb g = izb.g(i3, 30);
                        m09Var.setBackground(g0);
                        izb.j(m09Var, g0, M2, g, cybVar);
                        v9f.b(m09Var, 0.05f, 1.5f);
                        m09Var.addView(textView);
                        uyb uybVar = u42Var.a;
                        uybVar.setClipChildren(false);
                        uybVar.addView(m09Var, l3f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    id6Var.setText(spannableStringBuilder);
                } else {
                    nzaVar.setVisibility(0);
                    if (adaVar.G.f) {
                        nzaVar.setText(ki6.M0(2131747821, null));
                        u42Var.setSubtitle(ki6.M0(2131747819, null));
                    } else {
                        nzaVar.setText(ki6.M0(2131747778, null));
                        u42Var.setSubtitle(ki6.M0(2131747777, null));
                    }
                }
                u42Var.e(false, false);
                view = u42Var;
                break;
            case 6:
                ro4 ro4Var2 = new ro4(adaVar.getContext(), s83Var);
                ro4Var2.setIsSingleCell(true);
                ro4Var2.setIgnoreHeightCheck(true);
                ro4Var2.setItemsCount(20);
                ro4Var2.setViewType(28);
                ro4Var2.x = false;
                view = ro4Var2;
                break;
            case 11:
            case 12:
                id6 id6Var2 = new id6(adaVar.getContext(), null);
                id6Var2.setTextSize(1, 13.0f);
                izb.X(id6Var2, gyb.s6, s83Var);
                izb.G(id6Var2, gyb.D6, s83Var);
                int M3 = bm.M(16.0f);
                int M4 = bm.M(21.0f);
                id6Var2.setPadding(M4, M3, M4, M3);
                id6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                id6Var2.setGravity(17);
                id6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    id6Var2.setText(bm.Q2(ki6.M0(2131744003, null), -1, 0, new du9(this, (byte) 27), null));
                } else {
                    id6Var2.setText(ki6.M0(2131745197, null));
                }
                id6Var2.setLayoutParams(new tg9(-1, -2));
                view = id6Var2;
                break;
        }
        return new qf9(view);
    }
}
