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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class yba extends jf9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ cca d;

    public yba(cca ccaVar) {
        this.d = ccaVar;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return kg9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        cca ccaVar = this.d;
        bca bcaVar = ccaVar.I;
        int i = 0;
        if (ccaVar.U) {
            arrayList.add(new vba(0));
            arrayList.add(new vba(6));
        } else {
            arrayList.add(new vba(0));
            if (bcaVar != null) {
                qba qbaVar = bcaVar.s;
                boolean z = bcaVar.j;
                if (bcaVar.b() <= 0 && (z || (!bcaVar.e && !bcaVar.m))) {
                    if (!TextUtils.isEmpty(qbaVar.c)) {
                        arrayList.add(new vba(7));
                    } else if (z) {
                        arrayList.add(new vba(5));
                    } else if (bcaVar.a <= 0) {
                        arrayList.add(new vba(5));
                    } else if (qbaVar.b) {
                        arrayList.add(new vba(8));
                    } else {
                        arrayList.add(new vba(10));
                    }
                }
            }
            if (bcaVar != null) {
                ArrayList arrayList2 = bcaVar.g;
                ArrayList arrayList3 = bcaVar.i;
                if (bcaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new vba((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new vba((zrc) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (bcaVar != null) {
                if (bcaVar.e || bcaVar.m) {
                    if (bcaVar.b() <= 0) {
                        arrayList.add(new vba(6));
                    } else {
                        arrayList.add(new vba(4));
                    }
                } else if (bcaVar.k) {
                    arrayList.add(new vba(11));
                } else {
                    qba qbaVar2 = bcaVar.s;
                    if (bcaVar.b() < bcaVar.a && TextUtils.isEmpty(qbaVar2.c) && !qbaVar2.b) {
                        arrayList.add(new vba(12));
                    }
                }
            }
        }
        arrayList.add(new vba(9));
        f();
    }

    @Override // of9
    public final int b() {
        return this.c.size();
    }

    @Override // of9
    public final int d(int i) {
        return ((vba) this.c.get(i)).a;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        cic cicVar;
        TLRPC.Message message;
        long j;
        tub tubVar;
        qzc qzcVar;
        String str;
        long j2;
        boolean z;
        float f;
        byte b;
        String str2;
        TLRPC.Message message2;
        if (kg9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            vba vbaVar = (vba) arrayList.get(i);
            sb9 sb9Var = (sb9) kg9Var.a;
            zrc zrcVar = vbaVar.b;
            TL_stories.StoryReaction storyReaction = vbaVar.c;
            if (zrcVar != null) {
                if (zrcVar instanceof csc) {
                    cicVar = zrcVar.peer_id;
                } else if (!(zrcVar instanceof bsc) || (message2 = zrcVar.message) == null) {
                    cicVar = new tic();
                    cicVar.user_id = zrcVar.user_id;
                } else {
                    cicVar = message2.peer_id;
                }
            } else if (storyReaction != null) {
                cicVar = storyReaction.peer_id;
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicForward) && (message = storyReaction.message) != null) {
                    cicVar = message.peer_id;
                }
            } else {
                cicVar = null;
            }
            long n = fj3.n(cicVar);
            cca ccaVar = this.d;
            int i2 = ccaVar.w;
            if (n >= 0) {
                qzcVar = gj7.w1(i2).b2(Long.valueOf(n));
                j = n;
                tubVar = null;
            } else {
                tub O0 = gj7.w1(i2).O0(Long.valueOf(-n));
                j = n;
                tubVar = O0;
                qzcVar = null;
            }
            boolean remove = ccaVar.J.p.remove(Long.valueOf(j));
            if (zrcVar == null) {
                TLRPC.Reaction reaction = null;
                qzc qzcVar2 = qzcVar;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = id9.e(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        sb9Var.c(qzcVar2, tubVar, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        sb9Var.c(qzcVar2, tubVar, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        ica icaVar = ccaVar.H;
                        sb9Var.c(qzcVar2, tubVar, null, false, j3, icaVar == null ? null : icaVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((vba) arrayList.get(i + 1)).a : (byte) -1;
                    sb9Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    sb9Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = zrcVar.reaction;
            if (reaction3 == null || (str2 = id9.e(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (zrcVar instanceof csc) {
                f = 1.0f;
                b = 11;
                sb9Var.c(qzcVar, null, null, z, 0L, zrcVar.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                qzc qzcVar3 = qzcVar;
                if (zrcVar instanceof bsc) {
                    long j4 = zrcVar.message != null ? r8.date : j2;
                    ica icaVar2 = ccaVar.H;
                    sb9Var.c(qzcVar3, null, null, z, j4, icaVar2 == null ? null : icaVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = zrcVar.reaction;
                    }
                    sb9Var.c(qzcVar3, null, reaction4, z, zrcVar.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((vba) arrayList.get(i + 1)).a : (byte) -1;
            sb9Var.a = b3 == 1 || b3 == b || b3 == 12;
            sb9Var.a(false, ccaVar.b(zrcVar) ? f : 0.5f);
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        cca ccaVar = this.d;
        int i2 = ccaVar.w;
        x73 x73Var = ccaVar.s;
        byte b = 17;
        byte b2 = 1;
        byte b3 = 0;
        switch (i) {
            case 0:
                view = new wba(this, ccaVar.getContext(), b3);
                break;
            case 1:
                ac7 ac7Var = sb9.L;
                view = new xba(i2, x73Var, this, ccaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new wba(this, ccaVar.getContext(), b2);
                break;
            case 3:
                view = new so4(ccaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                kp4 kp4Var = new kp4(ccaVar.getContext(), x73Var);
                kp4Var.setIsSingleCell(true);
                kp4Var.setViewType(28);
                kp4Var.x = false;
                view = kp4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                o42 o42Var = new o42(ccaVar.J.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, x73Var, this, ccaVar.getContext());
                vxa vxaVar = o42Var.d;
                if (i == 7) {
                    vxaVar.setVisibility(8);
                    o42Var.setSubtitle(ki6.M0(2131747736, null));
                } else if (i == 8) {
                    vxaVar.setVisibility(8);
                    o42Var.setSubtitle(ki6.M0(2131747791, null));
                } else if (i == 10) {
                    vxaVar.setVisibility(0);
                    vxaVar.setText(ki6.M0(2131745118, null));
                    o42Var.setSubtitle(ki6.M0(2131745120, null));
                } else if (ccaVar.J.j) {
                    vxaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) nm.X2(ki6.M0(2131750794, null)));
                    boolean T3 = gj7.w1(i2).T3();
                    kd6 kd6Var = o42Var.e;
                    if (!T3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) nm.S2(ki6.M0(2131750793, null), -1, 0, new i7a(ccaVar, (byte) 6), null));
                        String M0 = ki6.M0(2131748649, null);
                        i7a i7aVar = new i7a(ccaVar, (byte) 6);
                        ((LinearLayout.LayoutParams) kd6Var.getLayoutParams()).topMargin = nm.M(12.0f);
                        TextView textView = new TextView(o42Var.getContext());
                        textView.setText(M0);
                        int i3 = aje.Bi;
                        wie wieVar = o42Var.n;
                        cke.X(textView, i3, wieVar);
                        textView.setPadding(nm.M(45.0f), nm.M(12.0f), nm.M(45.0f), nm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(nm.o());
                        textView.setTextSize(1, 15.0f);
                        am8 am8Var = new am8(o42Var.getContext(), (byte) 18);
                        am8Var.setOnClickListener(new dja(i7aVar, b));
                        int M = nm.M(8.0f);
                        int i4 = aje.xi;
                        int u0 = aje.u0(i4, wieVar);
                        int p = ro2.p(aje.u0(i3, wieVar), 30);
                        wu9 h0 = aje.h0(M, M, M, M, u0, p, p);
                        yje M2 = cke.M(i4);
                        yje g = cke.g(i3, 30);
                        am8Var.setBackground(h0);
                        cke.j(am8Var, h0, M2, g, wieVar);
                        cxh.b(am8Var, 0.05f, 1.5f);
                        am8Var.addView(textView);
                        oje ojeVar = o42Var.a;
                        ojeVar.setClipChildren(false);
                        ojeVar.addView(am8Var, nqh.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    kd6Var.setText(spannableStringBuilder);
                } else {
                    vxaVar.setVisibility(0);
                    if (ccaVar.J.f) {
                        vxaVar.setText(ki6.M0(2131747744, null));
                        o42Var.setSubtitle(ki6.M0(2131747742, null));
                    } else {
                        vxaVar.setText(ki6.M0(2131747701, null));
                        o42Var.setSubtitle(ki6.M0(2131747700, null));
                    }
                }
                o42Var.e(false, false);
                view = o42Var;
                break;
            case 6:
                kp4 kp4Var2 = new kp4(ccaVar.getContext(), x73Var);
                kp4Var2.setIsSingleCell(true);
                kp4Var2.setIgnoreHeightCheck(true);
                kp4Var2.setItemsCount(20);
                kp4Var2.setViewType(28);
                kp4Var2.x = false;
                view = kp4Var2;
                break;
            case 11:
            case 12:
                kd6 kd6Var2 = new kd6(ccaVar.getContext(), null);
                kd6Var2.setTextSize(1, 13.0f);
                cke.X(kd6Var2, aje.s6, x73Var);
                cke.G(kd6Var2, aje.D6, x73Var);
                int M3 = nm.M(16.0f);
                int M4 = nm.M(21.0f);
                kd6Var2.setPadding(M4, M3, M4, M3);
                kd6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                kd6Var2.setGravity(17);
                kd6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    kd6Var2.setText(nm.S2(ki6.M0(2131743896, null), -1, 0, new i7a(this, (byte) 5), null));
                } else {
                    kd6Var2.setText(ki6.M0(2131745119, null));
                }
                kd6Var2.setLayoutParams(new wf9(-1, -2));
                view = kd6Var2;
                break;
        }
        return new ue9(view);
    }
}
