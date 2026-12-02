// default package

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.net.URLEncoder;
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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w29 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w29(Context context, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 22;
        this.b = context;
        this.c = starsTransaction;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        sfd sfdVar;
        TL_stars.SavedStarGift savedStarGift;
        c9b j;
        byte b = 2;
        sfd sfdVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        uwa uwaVar = null;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                z29 z29Var = (z29) this.c;
                Context context = (Context) this.b;
                StringBuilder sb = new StringBuilder();
                String obj = z29Var.a[0].getText().toString();
                String obj2 = z29Var.a[3].getText().toString();
                String obj3 = z29Var.a[2].getText().toString();
                String obj4 = z29Var.a[1].getText().toString();
                String obj5 = z29Var.a[4].getText().toString();
                try {
                    if (z29Var.w != 3) {
                        if (!TextUtils.isEmpty(obj)) {
                            sb.append("server=");
                            sb.append(URLEncoder.encode(obj, "UTF-8"));
                        }
                        if (!TextUtils.isEmpty(obj4)) {
                            if (sb.length() != 0) {
                                sb.append("&");
                            }
                            sb.append("port=");
                            sb.append(URLEncoder.encode(obj4, "UTF-8"));
                        }
                        if (z29Var.w == 2) {
                            str = "https://t.me/proxy?";
                            if (sb.length() != 0) {
                                sb.append("&");
                            }
                            sb.append("secret=");
                            sb.append(URLEncoder.encode(obj5, "UTF-8"));
                        } else {
                            str = "https://t.me/socks?";
                            if (!TextUtils.isEmpty(obj3)) {
                                if (sb.length() != 0) {
                                    sb.append("&");
                                }
                                sb.append("user=");
                                sb.append(URLEncoder.encode(obj3, "UTF-8"));
                            }
                            if (!TextUtils.isEmpty(obj2)) {
                                if (sb.length() != 0) {
                                    sb.append("&");
                                }
                                sb.append("pass=");
                                sb.append(URLEncoder.encode(obj2, "UTF-8"));
                            }
                        }
                        if (sb.length() != 0) {
                            z29Var.b0(context, str.concat(sb.toString()));
                            break;
                        }
                    } else {
                        ka6 a = t29.a();
                        a.o(z29Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        z29Var.b0(context, a.c().e());
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                u39 u39Var = (u39) this.c;
                Context context2 = (Context) this.b;
                Uri C0 = ol.C0(u39Var.h1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        ol.X(context2).startActivityForResult(Intent.createChooser(intent, u39Var.k0.getText()), 500);
                        break;
                    } catch (ActivityNotFoundException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                break;
            case 2:
                String str2 = (String) this.c;
                Context context3 = (Context) this.b;
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", str2);
                Intent createChooser = Intent.createChooser(intent2, pf6.M0(2131745173, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context3.startActivity(createChooser);
                break;
            case 3:
                sa9 sa9Var = (sa9) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                ArrayList arrayList = sa9Var.O1;
                if (!arrayList.isEmpty()) {
                    s45 s45Var = sa9Var.R1;
                    if (!s45Var.R) {
                        s45Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj6 = arrayList.get(i);
                            i++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(uh3.n(tL_myBoost.peer)));
                        }
                        lo0.a(chat.id, arrayList2, new iv0((Object) sa9Var, (Object) chat, (Object) arrayList2, (Object) hashSet, (byte) 17), new lm7(sa9Var, (byte) 27));
                        break;
                    }
                }
                break;
            case 4:
                ((yi9) this.c).g0((bi9) this.b);
                break;
            case 5:
                xi9 xi9Var = (xi9) this.c;
                wi9 wi9Var = (wi9) this.b;
                cy5 I = cy5.I(xi9Var.c, xi9Var.H0, xi9Var.R1);
                I.b(R.drawable.menu_sort_value, pf6.M0(2131745853, null), new ti9(wi9Var, (byte) 3), false);
                I.b(R.drawable.menu_sort_date, pf6.M0(2131745857, null), new ti9(wi9Var, (byte) 4), false);
                I.b(R.drawable.menu_sort_number, pf6.M0(2131745855, null), new ti9(wi9Var, (byte) 5), false);
                I.t = false;
                I.j0 = true;
                I.d0(0.0f, ol.M(-8.0f));
                I.c0();
                break;
            case 6:
                ((hm9) this.c).k0((Context) this.b, view);
                break;
            case 7:
                n5a n5aVar = (n5a) this.c;
                Context context4 = (Context) this.b;
                if (n5aVar.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    k2a k2aVar = new k2a(n5aVar, zArr, b);
                    Pattern pattern = qj.a;
                    if (context4 != null) {
                        int w0 = xtb.w0(null, xtb.j5, false);
                        int w02 = xtb.w0(null, xtb.h5, false);
                        xtb.w0(null, xtb.Aj, false);
                        xtb.w0(null, xtb.Ej, false);
                        xtb.w0(null, xtb.E8, false);
                        xtb.w0(null, xtb.G8, false);
                        xtb.w0(null, xtb.i6, false);
                        int w03 = xtb.w0(null, xtb.Ji, false);
                        int w04 = xtb.w0(null, xtb.Fi, false);
                        int w05 = xtb.w0(null, xtb.Hi, false);
                        sfd sfdVar3 = new sfd(context4, null);
                        ((ky0) sfdVar3.a).u0 = false;
                        fv7 fv7Var = new fv7(context4, null);
                        fv7Var.setTextColor(w0);
                        fv7Var.setTextOffset(ol.M(10.0f));
                        fv7Var.setItemCount(5);
                        vi viVar = new vi(context4, null);
                        viVar.setItemCount(5);
                        viVar.setTextColor(w0);
                        viVar.setTextOffset(-ol.M(10.0f));
                        wi wiVar = new wi(context4, null);
                        wiVar.setItemCount(5);
                        wiVar.setTextColor(w0);
                        wiVar.setTextOffset(-ol.M(34.0f));
                        hi hiVar = new hi(context4, fv7Var, viVar, wiVar, (byte) 4);
                        hiVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context4);
                        hiVar.addView(frameLayout, tye.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context4);
                        textView.setText(pf6.M0(2131745241, null));
                        textView.setTextColor(w0);
                        wt2.t(textView, 1, 20.0f);
                        frameLayout.addView(textView, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new p8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context4);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        hiVar.addView(linearLayout, tye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        xb xbVar = new xb(context4, (byte) 4);
                        linearLayout.addView(fv7Var, tye.l(0.5f, 0, es7.s4));
                        fv7Var.setMinValue(0);
                        fv7Var.setMaxValue(365);
                        fv7Var.setWrapSelectorWheel(false);
                        fv7Var.setFormatter(new ig((byte) 4));
                        pe peVar = new pe((Object) fv7Var, (Object) viVar, (Object) wiVar, (byte) 2);
                        fv7Var.setOnValueChangedListener(peVar);
                        viVar.setMinValue(0);
                        viVar.setMaxValue(23);
                        linearLayout.addView(viVar, tye.l(0.2f, 0, es7.s4));
                        viVar.setFormatter(new ig((byte) 5));
                        viVar.setOnValueChangedListener(peVar);
                        wiVar.setMinValue(0);
                        wiVar.setMaxValue(59);
                        wiVar.setValue(0);
                        wiVar.setFormatter(new ig((byte) 6));
                        linearLayout.addView(wiVar, tye.l(0.3f, 0, es7.s4));
                        wiVar.setOnValueChangedListener(peVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            sfdVar = sfdVar3;
                        } else {
                            long j2 = currentTimeMillis * 1000;
                            sfdVar = sfdVar3;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j2);
                            if (timeInMillis >= 0) {
                                wiVar.setValue(calendar.get(12));
                                viVar.setValue(calendar.get(11));
                                fv7Var.setValue(timeInMillis);
                            }
                        }
                        qj.g(null, null, 0L, 0L, 0, fv7Var, viVar, wiVar);
                        xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                        xbVar.setGravity(17);
                        xbVar.setTextColor(w03);
                        xbVar.setTextSize(1, 14.0f);
                        xbVar.setTypeface(ol.o());
                        int M = ol.M(8.0f);
                        xbVar.setBackgroundDrawable(xtb.i0(M, M, M, M, w04, w05, w05));
                        xbVar.setText(pf6.M0(2131745243, null));
                        hiVar.addView(xbVar, tye.t(-1, 48, 83, 16, 15, 16, 16));
                        sfd sfdVar4 = sfdVar;
                        sfdVar2 = sfdVar4;
                        xbVar.setOnClickListener(new eg(fv7Var, viVar, wiVar, calendar, k2aVar, sfdVar4, (byte) 1));
                        ky0 ky0Var = (ky0) sfdVar2.a;
                        ky0Var.N = hiVar;
                        ky0Var.show();
                        ky0Var.o0(w02);
                        ky0Var.H(w02);
                    }
                    of ofVar = new of(n5aVar, zArr, (byte) 14);
                    ky0 ky0Var2 = (ky0) sfdVar2.a;
                    ky0Var2.G0 = ofVar;
                    ky0Var2.show();
                    n5aVar.x = ky0Var2;
                    n5aVar.a(false);
                    break;
                }
                break;
            case 8:
                s7a s7aVar = (s7a) this.c;
                g71 g71Var = (g71) this.b;
                HashSet hashSet2 = s7aVar.Q1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = s7aVar.P1.l;
                        int size2 = arrayList4.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size2) {
                                Object obj7 = arrayList4.get(i2);
                                i2++;
                                savedStarGift = (TL_stars.SavedStarGift) obj7;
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
                    g71Var.a(arrayList3);
                    s7aVar.dismiss();
                    break;
                }
                break;
            case 9:
                r7a r7aVar = (r7a) this.c;
                q7a q7aVar = (q7a) this.b;
                t2b t2bVar = r7aVar.c.P1;
                t2bVar.e = !t2bVar.e;
                q7aVar.run();
                t2bVar.k(true);
                break;
            case 10:
                v7a v7aVar = (v7a) this.c;
                ky7 ky7Var = (ky7) this.b;
                if (v7aVar.Q1.g() != 0) {
                    ky7Var.a(new ArrayList(v7aVar.R1.values()));
                    v7aVar.dismiss();
                    break;
                }
                break;
            case 11:
                s9a s9aVar = (s9a) this.c;
                pw9 pw9Var = (pw9) this.b;
                a61 a61Var = s9aVar.l1;
                if (a61Var.e0 && !a61Var.R) {
                    ol.u1(s9aVar.i1);
                    a61Var.setLoading(true);
                    pw9Var.a(s9aVar.u1);
                    break;
                }
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.b;
                sessionsActivity.getClass();
                alertDialog$Builder.a.M0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? es7.M2 : num.intValue() == 3 ? 365 : 0;
                TL_account.setAuthorizationTTL setauthorizationttl = new TL_account.setAuthorizationTTL();
                setauthorizationttl.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                kga kgaVar = sessionsActivity.a;
                if (kgaVar != null) {
                    kgaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new ng2(b2));
                break;
            case 13:
                bra braVar = (bra) this.c;
                q7 q7Var = (q7) this.b;
                if (q7Var.getFilter().h) {
                    if (!q7Var.a.f) {
                        q7Var.setSelectedForDelete(true);
                        break;
                    } else {
                        braVar.X(q7Var.getFilter());
                        break;
                    }
                }
                break;
            case 14:
                oua ouaVar = (oua) this.c;
                nua nuaVar = (nua) this.b;
                String str3 = nuaVar.a;
                if (nuaVar.b0) {
                    if (DictationAsr.y()) {
                        DictationAsr.h0(str3);
                    } else {
                        DictationAsr.j0(str3, !DictationAsr.C(str3));
                    }
                } else if (!nuaVar.d0) {
                    if (nuaVar.c0) {
                        DictationAsr.N(str3);
                        if (DictationAsr.y()) {
                            DictationAsr.h0(str3);
                        } else {
                            DictationAsr.j0(str3, true);
                        }
                    } else {
                        DictationAsr.t(nuaVar.h, str3);
                    }
                }
                nuaVar.e();
                ouaVar.h0();
                break;
            case 15:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                editTextBoldCursor.setText(f5b.K0(((Long) this.b).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 16:
                ywa ywaVar = (ywa) this.c;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.b;
                swa swaVar = ywaVar.f2;
                int i5 = ywaVar.q2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        uwa uwaVar2 = new uwa(swaVar.getUpgradeBackdropAttribute(), swaVar.getUpgradePatternAttribute(), swaVar.getUpgradeImageViewAttribute());
                        ywaVar.k2 = uwaVar2;
                        swaVar.setPreviewAttributes(uwaVar2);
                        ywaVar.W0(2);
                        break;
                    }
                } else {
                    swaVar.setPreviewingAttributes(arrayList5);
                    ywaVar.W0(1);
                    break;
                }
                break;
            case 17:
                twa twaVar = (twa) this.c;
                uwa uwaVar3 = (uwa) this.b;
                ywa ywaVar2 = twaVar.Q;
                int i6 = ywaVar2.q2;
                swa swaVar2 = ywaVar2.f2;
                if (i6 == 1) {
                    ywaVar2.k2 = new uwa(swaVar2.getUpgradeBackdropAttribute(), swaVar2.getUpgradePatternAttribute(), swaVar2.getUpgradeImageViewAttribute());
                    ywaVar2.W0(2);
                }
                int i7 = ywaVar2.a2.s;
                uwa uwaVar4 = ywaVar2.k2;
                if (uwaVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = uwaVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = uwaVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = uwaVar4.b;
                    if (i7 == 1) {
                        uwaVar = new uwa(uwaVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        uwaVar = new uwa(stargiftattributebackdrop, uwaVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        uwaVar = new uwa(stargiftattributebackdrop, stargiftattributepattern, uwaVar3.c);
                    }
                }
                ywaVar2.k2 = uwaVar;
                swaVar2.setPreviewAttributes(uwaVar);
                ywaVar2.Y0();
                break;
            case 18:
                q0b q0bVar = (q0b) this.c;
                ii2 ii2Var = (ii2) this.b;
                boolean z = !q0bVar.r3;
                q0bVar.r3 = z;
                ii2Var.c(z, true);
                break;
            case 19:
                k11.w(((q0b) this.c).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.b).fragment_listed_url, false);
                break;
            case 20:
                ((q0b) this.c).o2((CharSequence) this.b);
                break;
            case 21:
                pza pzaVar = (pza) this.c;
                stb stbVar = (stb) this.b;
                if (pzaVar.F.getAlpha() >= 1.0f && !pzaVar.i0 && !pzaVar.k0 && pzaVar.e0 != null) {
                    new ywa(pzaVar.getContext(), stbVar, pzaVar.a0, pzaVar.d0, pzaVar.e0, true).show();
                    break;
                }
                break;
            case 22:
                k11.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                break;
            case 23:
                u6b u6bVar = (u6b) this.c;
                m7b m7bVar = (m7b) this.b;
                p7b p7bVar = u6bVar.e0;
                p7bVar.getOrCreateStoryViewer().G(p7bVar.getParentActivity(), m7bVar.b(), p7bVar.D0, fcb.a(p7bVar.T));
                break;
            case 24:
                y6b y6bVar = (y6b) this.c;
                m86 m86Var = (m86) this.b;
                int i8 = y6bVar.c;
                z6b z6bVar = y6bVar.d;
                kn4 kn4Var = y6bVar.a;
                if (kn4Var.c) {
                    ArrayList arrayList6 = z6bVar.n;
                    mg0 mg0Var = z6bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            b2 = 1;
                        } else if (i9 == i8 || !((y6b) arrayList6.get(i9)).a.c || !((y6b) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    z6bVar.f();
                    if (b2 == 0) {
                        kn4Var.setChecked(!kn4Var.b);
                        m86Var.n = kn4Var.b;
                        z6bVar.b.z();
                        if (z6bVar.r.c > 0 && i8 < mg0Var.d.size()) {
                            ((m86) mg0Var.d.get(i8)).n = kn4Var.b;
                            mg0Var.z();
                            break;
                        }
                    } else {
                        ol.A3(kn4Var);
                        break;
                    }
                }
                break;
            case 25:
                f9b f9bVar = (f9b) this.c;
                o62 o62Var = (o62) this.b;
                c9b[] c9bVarArr = f9bVar.I;
                if (c9bVarArr != null && c9bVarArr.length != 0 && f9bVar.J != null && (j = f9bVar.j(f9bVar.o0, f9bVar.p0)) != null) {
                    o62Var.a(j);
                    break;
                }
                break;
            case 26:
                jab jabVar = (jab) this.c;
                r8b r8bVar = (r8b) this.b;
                oy2.e().l(jabVar.r.c2);
                oy2.e().n(r8bVar);
                break;
            case 27:
                meb mebVar = (meb) this.c;
                ieb iebVar = (ieb) this.b;
                bw3 bw3Var = mebVar.P1;
                try {
                    charSequence = ((ClipboardManager) mebVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(mebVar.getContext());
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                if (charSequence != null) {
                    bw3Var.d.setText(charSequence.toString());
                    aw3 aw3Var = bw3Var.d;
                    aw3Var.setSelection(0, aw3Var.getText().length());
                }
                iebVar.run();
                break;
            case 28:
                ohb ohbVar = (ohb) this.c;
                new yeb((Activity) this.b, ohbVar.c, true, ohbVar.y0, new zfb(ohbVar, (byte) 21), ohbVar.a).show();
                break;
            default:
                ((wl3) this.c).a((TLRPC.TL_payments_checkedGiftCode) this.b);
                break;
        }
    }

    public /* synthetic */ w29(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
