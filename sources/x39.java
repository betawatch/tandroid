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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class x39 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x39(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object[] objArr;
        String str;
        in6 in6Var;
        TL_stars.SavedStarGift savedStarGift;
        yab j;
        in6 in6Var2 = null;
        CharSequence charSequence = null;
        r12 = null;
        rya ryaVar = null;
        byte b = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                c49 c49Var = (c49) this.b;
                c64 c64Var = (c64) this.c;
                if (c49Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, c49Var.getValue());
                    lh6 lh6Var = (lh6) c64Var.b;
                    TLRPC.User user = (TLRPC.User) c64Var.c;
                    if (lh6Var.getLocationController().h(lh6Var.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lh6Var.getParentActivity());
                        alertDialog$Builder.a.S = fg6.M0(2131745126, null);
                        alertDialog$Builder.a.U = fg6.M0(2131745127, null);
                        alertDialog$Builder.j(fg6.M0(2131745128, null), new qf((Object) lh6Var, (Object) user, max, (byte) 8));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        lh6Var.showDialog(alertDialog$Builder.a);
                        objArr = false;
                    } else {
                        lh6Var.O.M = true;
                        lh6Var.c.setImageResource(R.drawable.msg_location_alert2);
                        lh6Var.r0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        lh6Var.getLocationController().o(max, lh6Var.m0, true);
                        objArr = true;
                    }
                    if (objArr != false) {
                        c49Var.a();
                        break;
                    }
                }
                break;
            case 1:
                q49 q49Var = (q49) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = q49Var.a[0].getText().toString();
                String obj2 = q49Var.a[3].getText().toString();
                String obj3 = q49Var.a[2].getText().toString();
                String obj4 = q49Var.a[1].getText().toString();
                String obj5 = q49Var.a[4].getText().toString();
                try {
                    if (q49Var.w != 3) {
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
                        if (q49Var.w == 2) {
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
                            q49Var.b0(context, str.concat(sb.toString()));
                            break;
                        }
                    } else {
                        ab6 a = k49.a();
                        a.o(q49Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        q49Var.b0(context, a.c().e());
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 2:
                m59 m59Var = (m59) this.b;
                Context context2 = (Context) this.c;
                Uri C0 = ul.C0(m59Var.h1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        ul.X(context2).startActivityForResult(Intent.createChooser(intent, m59Var.k0.getText()), 500);
                        break;
                    } catch (ActivityNotFoundException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                break;
            case 3:
                String str2 = (String) this.b;
                Context context3 = (Context) this.c;
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", str2);
                Intent createChooser = Intent.createChooser(intent2, fg6.M0(2131745131, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context3.startActivity(createChooser);
                break;
            case 4:
                jc9 jc9Var = (jc9) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ArrayList arrayList = jc9Var.O1;
                if (!arrayList.isEmpty()) {
                    h55 h55Var = jc9Var.R1;
                    if (!h55Var.R) {
                        h55Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj6 = arrayList.get(i);
                            i++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(ai3.n(tL_myBoost.peer)));
                        }
                        ro0.a(chat.id, arrayList2, new ov0((Object) jc9Var, (Object) chat, (Object) arrayList2, (Object) hashSet, (byte) 18), new cn7(jc9Var, (byte) 26));
                        break;
                    }
                }
                break;
            case 5:
                ((pk9) this.b).g0((sj9) this.c);
                break;
            case 6:
                ok9 ok9Var = (ok9) this.b;
                nk9 nk9Var = (nk9) this.c;
                sy5 I = sy5.I(ok9Var.c, ok9Var.H0, ok9Var.R1);
                I.b(R.drawable.menu_sort_value, fg6.M0(2131745811, null), new kk9(nk9Var, (byte) 3), false);
                I.b(R.drawable.menu_sort_date, fg6.M0(2131745815, null), new kk9(nk9Var, (byte) 4), false);
                I.b(R.drawable.menu_sort_number, fg6.M0(2131745813, null), new kk9(nk9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, ul.M(-8.0f));
                I.c0();
                break;
            case 7:
                ((yn9) this.b).k0((Context) this.c, view);
                break;
            case 8:
                g7a g7aVar = (g7a) this.b;
                Context context4 = (Context) this.c;
                if (g7aVar.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    b7a b7aVar = new b7a(g7aVar, zArr, b2);
                    Pattern pattern = xj.a;
                    if (context4 != null) {
                        int x0 = svb.x0(null, svb.j5, false);
                        int x02 = svb.x0(null, svb.h5, false);
                        svb.x0(null, svb.yj, false);
                        svb.x0(null, svb.Cj, false);
                        svb.x0(null, svb.E8, false);
                        svb.x0(null, svb.G8, false);
                        svb.x0(null, svb.i6, false);
                        int x03 = svb.x0(null, svb.Hi, false);
                        int x04 = svb.x0(null, svb.Di, false);
                        int x05 = svb.x0(null, svb.Fi, false);
                        in6 in6Var3 = new in6(context4, null);
                        ((qy0) in6Var3.a).u0 = false;
                        ww7 ww7Var = new ww7(context4, null);
                        ww7Var.setTextColor(x0);
                        ww7Var.setTextOffset(ul.M(10.0f));
                        ww7Var.setItemCount(5);
                        cj cjVar = new cj(context4, null);
                        cjVar.setItemCount(5);
                        cjVar.setTextColor(x0);
                        cjVar.setTextOffset(-ul.M(10.0f));
                        dj djVar = new dj(context4, null);
                        djVar.setItemCount(5);
                        djVar.setTextColor(x0);
                        djVar.setTextOffset(-ul.M(34.0f));
                        oi oiVar = new oi(context4, ww7Var, cjVar, djVar, (byte) 4);
                        oiVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context4);
                        oiVar.addView(frameLayout, n0f.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context4);
                        textView.setText(fg6.M0(2131745199, null));
                        textView.setTextColor(x0);
                        gu2.s(textView, 1, 20.0f);
                        frameLayout.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new r8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context4);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        oiVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        zb zbVar = new zb(context4, (byte) 4);
                        linearLayout.addView(ww7Var, n0f.l(0.5f, 0, yt7.s4));
                        ww7Var.setMinValue(0);
                        ww7Var.setMaxValue(365);
                        ww7Var.setWrapSelectorWheel(false);
                        ww7Var.setFormatter(new pg((byte) 4));
                        we weVar = new we((Object) ww7Var, (Object) cjVar, (Object) djVar, (byte) 2);
                        ww7Var.setOnValueChangedListener(weVar);
                        cjVar.setMinValue(0);
                        cjVar.setMaxValue(23);
                        linearLayout.addView(cjVar, n0f.l(0.2f, 0, yt7.s4));
                        cjVar.setFormatter(new pg((byte) 5));
                        cjVar.setOnValueChangedListener(weVar);
                        djVar.setMinValue(0);
                        djVar.setMaxValue(59);
                        djVar.setValue(0);
                        djVar.setFormatter(new pg((byte) 6));
                        linearLayout.addView(djVar, n0f.l(0.3f, 0, yt7.s4));
                        djVar.setOnValueChangedListener(weVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            in6Var = in6Var3;
                        } else {
                            long j2 = currentTimeMillis * 1000;
                            in6Var = in6Var3;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j2);
                            if (timeInMillis >= 0) {
                                djVar.setValue(calendar.get(12));
                                cjVar.setValue(calendar.get(11));
                                ww7Var.setValue(timeInMillis);
                            }
                        }
                        xj.g(null, null, 0L, 0L, 0, ww7Var, cjVar, djVar);
                        zbVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                        zbVar.setGravity(17);
                        zbVar.setTextColor(x03);
                        zbVar.setTextSize(1, 14.0f);
                        zbVar.setTypeface(ul.o());
                        int M = ul.M(8.0f);
                        zbVar.setBackgroundDrawable(svb.i0(M, M, M, M, x04, x05, x05));
                        zbVar.setText(fg6.M0(2131745201, null));
                        oiVar.addView(zbVar, n0f.t(-1, 48, 83, 16, 15, 16, 16));
                        in6 in6Var4 = in6Var;
                        in6Var2 = in6Var4;
                        zbVar.setOnClickListener(new lg(ww7Var, cjVar, djVar, calendar, b7aVar, in6Var4, (byte) 1));
                        qy0 qy0Var = (qy0) in6Var2.a;
                        qy0Var.N = oiVar;
                        qy0Var.show();
                        qy0Var.o0(x02);
                        qy0Var.G(x02);
                    }
                    vf vfVar = new vf(g7aVar, zArr, (byte) 14);
                    qy0 qy0Var2 = (qy0) in6Var2.a;
                    qy0Var2.G0 = vfVar;
                    qy0Var2.show();
                    g7aVar.x = qy0Var2;
                    g7aVar.a(false);
                    break;
                }
                break;
            case 9:
                k9a k9aVar = (k9a) this.b;
                m71 m71Var = (m71) this.c;
                HashSet hashSet2 = k9aVar.Q1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = k9aVar.P1.l;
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
                    m71Var.a(arrayList3);
                    k9aVar.dismiss();
                    break;
                }
                break;
            case 10:
                j9a j9aVar = (j9a) this.b;
                i9a i9aVar = (i9a) this.c;
                o4b o4bVar = j9aVar.c.P1;
                o4bVar.e = !o4bVar.e;
                i9aVar.run();
                o4bVar.k(true);
                break;
            case 11:
                n9a n9aVar = (n9a) this.b;
                vr7 vr7Var = (vr7) this.c;
                if (n9aVar.Q1.g() != 0) {
                    vr7Var.a(new ArrayList(n9aVar.R1.values()));
                    n9aVar.dismiss();
                    break;
                }
                break;
            case 12:
                lba lbaVar = (lba) this.b;
                iy9 iy9Var = (iy9) this.c;
                g61 g61Var = lbaVar.l1;
                if (g61Var.e0 && !g61Var.R) {
                    ul.v1(lbaVar.i1);
                    g61Var.setLoading(true);
                    iy9Var.a(lbaVar.u1);
                    break;
                }
                break;
            case 13:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder2 = (AlertDialog$Builder) this.c;
                sessionsActivity.getClass();
                alertDialog$Builder2.a.J0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? yt7.M2 : num.intValue() == 3 ? 365 : 0;
                TL_account.setAuthorizationTTL setauthorizationttl = new TL_account.setAuthorizationTTL();
                setauthorizationttl.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                cia ciaVar = sessionsActivity.a;
                if (ciaVar != null) {
                    ciaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new sg2(b));
                break;
            case 14:
                ata ataVar = (ata) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        break;
                    } else {
                        ataVar.X(s7Var.getFilter());
                        break;
                    }
                }
                break;
            case 15:
                jwa jwaVar = (jwa) this.b;
                iwa iwaVar = (iwa) this.c;
                String str3 = iwaVar.a;
                if (iwaVar.b0) {
                    if (DictationAsr.A()) {
                        DictationAsr.m0(str3);
                    } else {
                        DictationAsr.o0(str3, !DictationAsr.E(str3));
                    }
                } else if (!iwaVar.d0) {
                    if (iwaVar.c0) {
                        DictationAsr.R(str3);
                        if (DictationAsr.A()) {
                            DictationAsr.m0(str3);
                        } else {
                            DictationAsr.o0(str3, true);
                        }
                    } else {
                        DictationAsr.u(iwaVar.h, str3);
                    }
                }
                iwaVar.e();
                jwaVar.i0();
                break;
            case 16:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(c7b.K0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 17:
                vya vyaVar = (vya) this.b;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.c;
                pya pyaVar = vyaVar.f2;
                int i5 = vyaVar.q2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        rya ryaVar2 = new rya(pyaVar.getUpgradeBackdropAttribute(), pyaVar.getUpgradePatternAttribute(), pyaVar.getUpgradeImageViewAttribute());
                        vyaVar.k2 = ryaVar2;
                        pyaVar.setPreviewAttributes(ryaVar2);
                        vyaVar.W0(2);
                        break;
                    }
                } else {
                    pyaVar.setPreviewingAttributes(arrayList5);
                    vyaVar.W0(1);
                    break;
                }
                break;
            case 18:
                qya qyaVar = (qya) this.b;
                rya ryaVar3 = (rya) this.c;
                vya vyaVar2 = qyaVar.Q;
                int i6 = vyaVar2.q2;
                pya pyaVar2 = vyaVar2.f2;
                if (i6 == 1) {
                    vyaVar2.k2 = new rya(pyaVar2.getUpgradeBackdropAttribute(), pyaVar2.getUpgradePatternAttribute(), pyaVar2.getUpgradeImageViewAttribute());
                    vyaVar2.W0(2);
                }
                int i7 = vyaVar2.a2.s;
                rya ryaVar4 = vyaVar2.k2;
                if (ryaVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = ryaVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = ryaVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = ryaVar4.b;
                    if (i7 == 1) {
                        ryaVar = new rya(ryaVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        ryaVar = new rya(stargiftattributebackdrop, ryaVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        ryaVar = new rya(stargiftattributebackdrop, stargiftattributepattern, ryaVar3.c);
                    }
                }
                vyaVar2.k2 = ryaVar;
                pyaVar2.setPreviewAttributes(ryaVar);
                vyaVar2.Y0();
                break;
            case 19:
                m2b m2bVar = (m2b) this.b;
                ni2 ni2Var = (ni2) this.c;
                boolean z = !m2bVar.r3;
                m2bVar.r3 = z;
                ni2Var.c(z, true);
                break;
            case 20:
                q11.w(((m2b) this.b).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.c).fragment_listed_url, false);
                break;
            case 21:
                ((m2b) this.b).o2((CharSequence) this.c);
                break;
            case 22:
                l1b l1bVar = (l1b) this.b;
                nvb nvbVar = (nvb) this.c;
                if (l1bVar.F.getAlpha() >= 1.0f && !l1bVar.i0 && !l1bVar.k0 && l1bVar.e0 != null) {
                    new vya(l1bVar.getContext(), nvbVar, l1bVar.a0, l1bVar.d0, l1bVar.e0, true).show();
                    break;
                }
                break;
            case 23:
                q11.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                break;
            case 24:
                q8b q8bVar = (q8b) this.b;
                i9b i9bVar = (i9b) this.c;
                l9b l9bVar = q8bVar.e0;
                l9bVar.getOrCreateStoryViewer().G(l9bVar.getParentActivity(), i9bVar.b(), l9bVar.D0, deb.a(l9bVar.T));
                break;
            case 25:
                u8b u8bVar = (u8b) this.b;
                c96 c96Var = (c96) this.c;
                int i8 = u8bVar.c;
                v8b v8bVar = u8bVar.d;
                vn4 vn4Var = u8bVar.a;
                if (vn4Var.c) {
                    ArrayList arrayList6 = v8bVar.n;
                    sg0 sg0Var = v8bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            b = 1;
                        } else if (i9 == i8 || !((u8b) arrayList6.get(i9)).a.c || !((u8b) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    v8bVar.f();
                    if (b == 0) {
                        vn4Var.setChecked(!vn4Var.b);
                        c96Var.n = vn4Var.b;
                        v8bVar.b.z();
                        if (v8bVar.r.c > 0 && i8 < sg0Var.d.size()) {
                            ((c96) sg0Var.d.get(i8)).n = vn4Var.b;
                            sg0Var.z();
                            break;
                        }
                    } else {
                        ul.B3(vn4Var);
                        break;
                    }
                }
                break;
            case 26:
                bbb bbbVar = (bbb) this.b;
                t62 t62Var = (t62) this.c;
                yab[] yabVarArr = bbbVar.I;
                if (yabVarArr != null && yabVarArr.length != 0 && bbbVar.J != null && (j = bbbVar.j(bbbVar.o0, bbbVar.p0)) != null) {
                    t62Var.a(j);
                    break;
                }
                break;
            case 27:
                ecb ecbVar = (ecb) this.b;
                nab nabVar = (nab) this.c;
                ty2.e().l(ecbVar.r.c2);
                ty2.e().n(nabVar);
                break;
            case 28:
                jgb jgbVar = (jgb) this.b;
                geb gebVar = (geb) this.c;
                hw3 hw3Var = jgbVar.P1;
                try {
                    charSequence = ((ClipboardManager) jgbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(jgbVar.getContext());
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
                if (charSequence != null) {
                    hw3Var.d.setText(charSequence.toString());
                    gw3 gw3Var = hw3Var.d;
                    gw3Var.setSelection(0, gw3Var.getText().length());
                }
                gebVar.run();
                break;
            default:
                kjb kjbVar = (kjb) this.b;
                new vgb((Activity) this.c, kjbVar.c, true, kjbVar.y0, new vhb(kjbVar, (byte) 21), kjbVar.a).show();
                break;
        }
    }
}
