// default package

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y09 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y09(Context context, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 20;
        this.b = context;
        this.c = starsTransaction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02d6  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        jcd jcdVar;
        TL_stars.SavedStarGift savedStarGift;
        e6b j;
        byte b = 2;
        jcd jcdVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        xta xtaVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                z09 z09Var = (z09) this.c;
                Context context = (Context) this.b;
                Uri B0 = hm.B0(z09Var.l1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (B0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", B0);
                    try {
                        hm.W(context).startActivityForResult(Intent.createChooser(intent, z09Var.m0.getText()), 500);
                        break;
                    } catch (ActivityNotFoundException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                break;
            case 1:
                String str = (String) this.c;
                Context context2 = (Context) this.b;
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", str);
                Intent createChooser = Intent.createChooser(intent2, nd6.M0(2131745154, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context2.startActivity(createChooser);
                break;
            case 2:
                y79 y79Var = (y79) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                ArrayList arrayList = y79Var.S1;
                if (!arrayList.isEmpty()) {
                    a35 a35Var = y79Var.V1;
                    if (!a35Var.R) {
                        a35Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(fh3.n(tL_myBoost.peer)));
                        }
                        oo0.a(chat.id, arrayList2, new kv0((Object) y79Var, (Object) chat, (Object) arrayList2, (Object) hashSet, (byte) 17), new nk7(y79Var, (byte) 27));
                        break;
                    }
                }
                break;
            case 3:
                ((hg9) this.c).g0((kf9) this.b);
                break;
            case 4:
                gg9 gg9Var = (gg9) this.c;
                fg9 fg9Var = (fg9) this.b;
                bw5 G = bw5.G(gg9Var.c, gg9Var.J0, gg9Var.V1);
                G.b(R.drawable.menu_sort_value, nd6.M0(2131745834, null), new cg9(fg9Var, (byte) 3), false);
                G.b(R.drawable.menu_sort_date, nd6.M0(2131745838, null), new cg9(fg9Var, (byte) 4), false);
                G.b(R.drawable.menu_sort_number, nd6.M0(2131745836, null), new cg9(fg9Var, (byte) 5), false);
                G.t = false;
                G.e0 = true;
                G.b0(0.0f, hm.L(-8.0f));
                G.a0();
                break;
            case 5:
                ((qj9) this.c).k0((Context) this.b, view);
                break;
            case 6:
                v2a v2aVar = (v2a) this.c;
                Context context3 = (Context) this.b;
                if (v2aVar.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    sz9 sz9Var = new sz9(v2aVar, zArr, b);
                    Pattern pattern = jk.a;
                    if (context3 != null) {
                        int w0 = brb.w0(null, brb.j5, false);
                        int w02 = brb.w0(null, brb.h5, false);
                        brb.w0(null, brb.Aj, false);
                        brb.w0(null, brb.Ej, false);
                        brb.w0(null, brb.E8, false);
                        brb.w0(null, brb.G8, false);
                        brb.w0(null, brb.i6, false);
                        int w03 = brb.w0(null, brb.Ji, false);
                        int w04 = brb.w0(null, brb.Fi, false);
                        int w05 = brb.w0(null, brb.Hi, false);
                        jcd jcdVar3 = new jcd(context3, (wqb) null);
                        ((my0) jcdVar3.b).w0 = false;
                        ns7 ns7Var = new ns7(context3, null);
                        ns7Var.setTextColor(w0);
                        ns7Var.setTextOffset(hm.L(10.0f));
                        ns7Var.setItemCount(5);
                        oj ojVar = new oj(context3, null);
                        ojVar.setItemCount(5);
                        ojVar.setTextColor(w0);
                        ojVar.setTextOffset(-hm.L(10.0f));
                        pj pjVar = new pj(context3, null);
                        pjVar.setItemCount(5);
                        pjVar.setTextColor(w0);
                        pjVar.setTextOffset(-hm.L(34.0f));
                        aj ajVar = new aj(context3, ns7Var, ojVar, pjVar, (byte) 4);
                        ajVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context3);
                        ajVar.addView(frameLayout, dve.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context3);
                        textView.setText(nd6.M0(2131745222, null));
                        textView.setTextColor(w0);
                        ht2.t(textView, 1, 20.0f);
                        frameLayout.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new p8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context3);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        ajVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        xb xbVar = new xb(context3, (byte) 4);
                        linearLayout.addView(ns7Var, dve.l(0.5f, 0, op7.s4));
                        ns7Var.setMinValue(0);
                        ns7Var.setMaxValue(365);
                        ns7Var.setWrapSelectorWheel(false);
                        ns7Var.setFormatter(new bh((byte) 4));
                        jf jfVar = new jf((Object) ns7Var, (Object) ojVar, (Object) pjVar, (byte) 2);
                        ns7Var.setOnValueChangedListener(jfVar);
                        ojVar.setMinValue(0);
                        ojVar.setMaxValue(23);
                        linearLayout.addView(ojVar, dve.l(0.2f, 0, op7.s4));
                        ojVar.setFormatter(new bh((byte) 5));
                        ojVar.setOnValueChangedListener(jfVar);
                        pjVar.setMinValue(0);
                        pjVar.setMaxValue(59);
                        pjVar.setValue(0);
                        pjVar.setFormatter(new bh((byte) 6));
                        linearLayout.addView(pjVar, dve.l(0.3f, 0, op7.s4));
                        pjVar.setOnValueChangedListener(jfVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            jcdVar = jcdVar3;
                        } else {
                            long j2 = currentTimeMillis * 1000;
                            jcdVar = jcdVar3;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j2);
                            if (timeInMillis >= 0) {
                                pjVar.setValue(calendar.get(12));
                                ojVar.setValue(calendar.get(11));
                                ns7Var.setValue(timeInMillis);
                            }
                        }
                        jk.g(null, null, 0L, 0L, 0, ns7Var, ojVar, pjVar);
                        xbVar.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                        xbVar.setGravity(17);
                        xbVar.setTextColor(w03);
                        xbVar.setTextSize(1, 14.0f);
                        xbVar.setTypeface(hm.o());
                        int L = hm.L(8.0f);
                        xbVar.setBackgroundDrawable(brb.i0(L, L, L, L, w04, w05, w05));
                        xbVar.setText(nd6.M0(2131745224, null));
                        ajVar.addView(xbVar, dve.t(-1, 48, 83, 16, 15, 16, 16));
                        jcd jcdVar4 = jcdVar;
                        jcdVar2 = jcdVar4;
                        xbVar.setOnClickListener(new xg(ns7Var, ojVar, pjVar, calendar, sz9Var, jcdVar4, (byte) 1));
                        my0 my0Var = (my0) jcdVar2.b;
                        my0Var.O = ajVar;
                        my0Var.show();
                        my0Var.t0(w02);
                        my0Var.K(w02);
                    }
                    hg hgVar = new hg(v2aVar, zArr, (byte) 14);
                    my0 my0Var2 = (my0) jcdVar2.b;
                    my0Var2.I0 = hgVar;
                    my0Var2.show();
                    v2aVar.x = my0Var2;
                    v2aVar.a(false);
                    break;
                }
                break;
            case 7:
                z4a z4aVar = (z4a) this.c;
                i71 i71Var = (i71) this.b;
                HashSet hashSet2 = z4aVar.U1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = z4aVar.T1.l;
                        int size2 = arrayList4.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size2) {
                                Object obj2 = arrayList4.get(i2);
                                i2++;
                                savedStarGift = (TL_stars.SavedStarGift) obj2;
                                int i3 = savedStarGift.msg_id;
                                if ((i3 == 0 || i3 != longValue) && savedStarGift.saved_id != longValue) {
                                }
                            } else {
                                savedStarGift = null;
                            }
                        }
                        if (savedStarGift != null) {
                            arrayList3.add(savedStarGift);
                        }
                    }
                    i71Var.a(arrayList3);
                    z4aVar.dismiss();
                    break;
                }
                break;
            case 8:
                y4a y4aVar = (y4a) this.c;
                x4a x4aVar = (x4a) this.b;
                vza vzaVar = y4aVar.c.T1;
                vzaVar.e = !vzaVar.e;
                x4aVar.run();
                vzaVar.k(true);
                break;
            case 9:
                c5a c5aVar = (c5a) this.c;
                rv7 rv7Var = (rv7) this.b;
                if (c5aVar.U1.g() != 0) {
                    rv7Var.a(new ArrayList(c5aVar.V1.values()));
                    c5aVar.dismiss();
                    break;
                }
                break;
            case 10:
                z6a z6aVar = (z6a) this.c;
                xt9 xt9Var = (xt9) this.b;
                c61 c61Var = z6aVar.p1;
                if (c61Var.e0 && !c61Var.R) {
                    hm.t1(z6aVar.m1);
                    c61Var.setLoading(true);
                    xt9Var.a(z6aVar.y1);
                    break;
                }
                break;
            case 11:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.b;
                sessionsActivity.getClass();
                alertDialog$Builder.a.M0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? op7.M2 : num.intValue() == 3 ? 365 : 0;
                TL_account.setAuthorizationTTL setauthorizationttl = new TL_account.setAuthorizationTTL();
                setauthorizationttl.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                qda qdaVar = sessionsActivity.a;
                if (qdaVar != null) {
                    qdaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new dg2(r13));
                break;
            case 12:
                rra rraVar = (rra) this.c;
                qra qraVar = (qra) this.b;
                if (qraVar.a0) {
                    boolean y = DictationAsr.y();
                    String str2 = qraVar.a;
                    if (y) {
                        DictationAsr.b0(str2);
                    } else {
                        boolean A = DictationAsr.A(str2);
                        StringBuilder sb = new StringBuilder();
                        String[] I = DictationAsr.I();
                        int length = I.length;
                        while (r13 < length) {
                            String str3 = I[r13];
                            if (str3.equals(str2)) {
                                r13 = A ? r13 + 1 : (byte) 0;
                                if (sb.length() > 0) {
                                    sb.append(',');
                                }
                                sb.append(str3);
                            } else {
                                if (!DictationAsr.A(str3)) {
                                }
                                if (sb.length() > 0) {
                                }
                                sb.append(str3);
                            }
                        }
                        SharedPreferences.Editor putString = ye7.f1().edit().putString("asr_langs", sb.toString());
                        if (sb.length() == 0) {
                            putString.putBoolean("asr_auto", true);
                        }
                        putString.apply();
                    }
                } else if (!qraVar.b0) {
                    DictationAsr.t(qraVar.h);
                }
                qraVar.e();
                rraVar.g0();
                break;
            case 13:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                editTextBoldCursor.setText(h2b.K0(((Long) this.b).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 14:
                bua buaVar = (bua) this.c;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.b;
                vta vtaVar = buaVar.j2;
                int i5 = buaVar.u2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        xta xtaVar2 = new xta(vtaVar.getUpgradeBackdropAttribute(), vtaVar.getUpgradePatternAttribute(), vtaVar.getUpgradeImageViewAttribute());
                        buaVar.o2 = xtaVar2;
                        vtaVar.setPreviewAttributes(xtaVar2);
                        buaVar.c1(2);
                        break;
                    }
                } else {
                    vtaVar.setPreviewingAttributes(arrayList5);
                    buaVar.c1(1);
                    break;
                }
                break;
            case 15:
                wta wtaVar = (wta) this.c;
                xta xtaVar3 = (xta) this.b;
                bua buaVar2 = wtaVar.Q;
                int i6 = buaVar2.u2;
                vta vtaVar2 = buaVar2.j2;
                if (i6 == 1) {
                    buaVar2.o2 = new xta(vtaVar2.getUpgradeBackdropAttribute(), vtaVar2.getUpgradePatternAttribute(), vtaVar2.getUpgradeImageViewAttribute());
                    buaVar2.c1(2);
                }
                int i7 = buaVar2.e2.s;
                xta xtaVar4 = buaVar2.o2;
                if (xtaVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = xtaVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = xtaVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = xtaVar4.b;
                    if (i7 == 1) {
                        xtaVar = new xta(xtaVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        xtaVar = new xta(stargiftattributebackdrop, xtaVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        xtaVar = new xta(stargiftattributebackdrop, stargiftattributepattern, xtaVar3.c);
                    }
                }
                buaVar2.o2 = xtaVar;
                vtaVar2.setPreviewAttributes(xtaVar);
                buaVar2.e1();
                break;
            case 16:
                sxa sxaVar = (sxa) this.c;
                ai2 ai2Var = (ai2) this.b;
                boolean z2 = !sxaVar.v3;
                sxaVar.v3 = z2;
                ai2Var.c(z2, true);
                break;
            case 17:
                m11.w(((sxa) this.c).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.b).fragment_listed_url, false);
                break;
            case 18:
                ((sxa) this.c).u2((CharSequence) this.b);
                break;
            case 19:
                rwa rwaVar = (rwa) this.c;
                wqb wqbVar = (wqb) this.b;
                if (rwaVar.F.getAlpha() >= 1.0f && !rwaVar.i0 && !rwaVar.k0 && rwaVar.e0 != null) {
                    new bua(rwaVar.getContext(), wqbVar, rwaVar.a0, rwaVar.d0, rwaVar.e0, true).show();
                    break;
                }
                break;
            case 20:
                m11.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                break;
            case 21:
                v3b v3bVar = (v3b) this.c;
                n4b n4bVar = (n4b) this.b;
                q4b q4bVar = v3bVar.e0;
                q4bVar.getOrCreateStoryViewer().G(q4bVar.getParentActivity(), n4bVar.b(), q4bVar.D0, i9b.a(q4bVar.T));
                break;
            case 22:
                z3b z3bVar = (z3b) this.c;
                m66 m66Var = (m66) this.b;
                int i8 = z3bVar.c;
                a4b a4bVar = z3bVar.d;
                wl4 wl4Var = z3bVar.a;
                if (wl4Var.c) {
                    ArrayList arrayList6 = a4bVar.n;
                    pg0 pg0Var = a4bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            z = true;
                        } else if (i9 == i8 || !((z3b) arrayList6.get(i9)).a.c || !((z3b) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    a4bVar.f();
                    if (!z) {
                        wl4Var.setChecked(!wl4Var.b);
                        m66Var.n = wl4Var.b;
                        a4bVar.b.z();
                        if (a4bVar.r.c > 0 && i8 < pg0Var.d.size()) {
                            ((m66) pg0Var.d.get(i8)).n = wl4Var.b;
                            pg0Var.z();
                            break;
                        }
                    } else {
                        hm.z3(wl4Var);
                        break;
                    }
                }
                break;
            case 23:
                h6b h6bVar = (h6b) this.c;
                f62 f62Var = (f62) this.b;
                e6b[] e6bVarArr = h6bVar.I;
                if (e6bVarArr != null && e6bVarArr.length != 0 && h6bVar.J != null && (j = h6bVar.j(h6bVar.o0, h6bVar.p0)) != null) {
                    f62Var.a(j);
                    break;
                }
                break;
            case 24:
                l7b l7bVar = (l7b) this.c;
                t5b t5bVar = (t5b) this.b;
                xx2.e().l(l7bVar.r.g2);
                xx2.e().n(t5bVar);
                break;
            case 25:
                pbb pbbVar = (pbb) this.c;
                e5b e5bVar = (e5b) this.b;
                iv3 iv3Var = pbbVar.T1;
                try {
                    charSequence = ((ClipboardManager) pbbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(pbbVar.getContext());
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
                if (charSequence != null) {
                    iv3Var.d.setText(charSequence.toString());
                    hv3 hv3Var = iv3Var.d;
                    hv3Var.setSelection(0, hv3Var.getText().length());
                }
                e5bVar.run();
                break;
            case 26:
                seb sebVar = (seb) this.c;
                new ccb((Activity) this.b, sebVar.c, true, sebVar.y0, new ddb(sebVar, (byte) 21), sebVar.a).show();
                break;
            case 27:
                ((gl3) this.c).a((TLRPC.TL_payments_checkedGiftCode) this.b);
                break;
            case 28:
                ((gl3) this.c).a((TLRPC.Chat) this.b);
                break;
            default:
                CharSequence charSequence2 = (CharSequence) this.c;
                naa naaVar = (naa) this.b;
                hm.g(charSequence2);
                naaVar.run();
                break;
        }
    }

    public /* synthetic */ y09(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
