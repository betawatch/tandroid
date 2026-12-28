// default package

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zx8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object[] objArr;
        String str;
        l8a l8aVar;
        lj ljVar;
        i75 i75Var;
        dmc dmcVar;
        jbb j;
        byte b = 2;
        i75 i75Var2 = null;
        CharSequence charSequence = null;
        r13 = null;
        cza czaVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                j8d j8dVar = (j8d) this.c;
                RectF rectF = ProfileActivity.o7;
                n41.e();
                e21.u(profileActivity.getParentActivity(), j8dVar.url);
                break;
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                tub tubVar = (tub) this.c;
                RectF rectF2 = ProfileActivity.o7;
                long j2 = profileActivity2.h1;
                long j3 = profileActivity2.H1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = tubVar.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity2.K2;
                lf2 lf2Var = new lf2(j2, j3, null, tL_chatBannedRights, channelParticipant != null ? channelParticipant.banned_rights : null, "", 1, true, false, null);
                lf2Var.b1 = new xy8(profileActivity2, tubVar, lf2Var);
                profileActivity2.presentFragment(lf2Var);
                break;
            case 2:
                q59 q59Var = (q59) this.b;
                ix3 ix3Var = (ix3) this.c;
                if (q59Var.N.getTag() == null) {
                    int max = (int) Math.max(1.0f, q59Var.getValue());
                    qj6 qj6Var = (qj6) ix3Var.b;
                    qzc qzcVar = (qzc) ix3Var.c;
                    if (qj6Var.getLocationController().h(qj6Var.p0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qj6Var.getParentActivity());
                        alertDialog$Builder.a.V = ki6.M0(2131745009, null);
                        alertDialog$Builder.a.X = ki6.M0(2131745010, null);
                        alertDialog$Builder.j(ki6.M0(2131745011, null), new tg((Object) qj6Var, (Object) qzcVar, max, (byte) 8));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        qj6Var.showDialog(alertDialog$Builder.a);
                        objArr = false;
                    } else {
                        qj6Var.R.P = true;
                        qj6Var.c.setImageResource(R.drawable.msg_location_alert2);
                        qj6Var.z0().k(0L, 24, Integer.valueOf(max), qzcVar, null, null);
                        qj6Var.getLocationController().o(max, qj6Var.p0, true);
                        objArr = true;
                    }
                    if (objArr != false) {
                        q59Var.a();
                        break;
                    }
                }
                break;
            case 3:
                d69 d69Var = (d69) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = d69Var.a[0].getText().toString();
                String obj2 = d69Var.a[3].getText().toString();
                String obj3 = d69Var.a[2].getText().toString();
                String obj4 = d69Var.a[1].getText().toString();
                String obj5 = d69Var.a[4].getText().toString();
                try {
                    if (d69Var.w != 3) {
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
                        if (d69Var.w == 2) {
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
                            d69Var.j0(context, str.concat(sb.toString()));
                            break;
                        }
                    } else {
                        hd6 a = y59.a();
                        a.o(d69Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        d69Var.j0(context, a.c().e());
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 4:
                z69 z69Var = (z69) this.b;
                Context context2 = (Context) this.c;
                Uri D0 = nm.D0(z69Var.k1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (D0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", D0);
                    try {
                        nm.X(context2).startActivityForResult(Intent.createChooser(intent, z69Var.n0.getText()), 500);
                        break;
                    } catch (ActivityNotFoundException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                break;
            case 5:
                String str2 = (String) this.b;
                Context context3 = (Context) this.c;
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", str2);
                Intent createChooser = Intent.createChooser(intent2, ki6.M0(2131745014, null));
                createChooser.setFlags(TLObject.FLAG_28);
                context3.startActivity(createChooser);
                break;
            case 6:
                sd9 sd9Var = (sd9) this.b;
                tub tubVar2 = (tub) this.c;
                ArrayList arrayList = sd9Var.R1;
                if (!arrayList.isEmpty()) {
                    u85 u85Var = sd9Var.U1;
                    if (!u85Var.U) {
                        u85Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj6 = arrayList.get(i);
                            i++;
                            ngc ngcVar = (ngc) obj6;
                            arrayList2.add(Integer.valueOf(ngcVar.slot));
                            hashSet.add(Long.valueOf(fj3.n(ngcVar.peer)));
                        }
                        mp0.a(tubVar2.id, arrayList2, new bw0((Object) sd9Var, (Object) tubVar2, (Object) arrayList2, (Object) hashSet, (byte) 18), new gb7(sd9Var, (byte) 28));
                        break;
                    }
                }
                break;
            case 7:
                nl9 nl9Var = (nl9) this.b;
                ml9 ml9Var = (ml9) this.c;
                g16 I = g16.I(nl9Var.c, nl9Var.K0, nl9Var.U1);
                I.b(R.drawable.menu_sort_value, ki6.M0(2131745700, null), new hl9(ml9Var, (byte) 3), false);
                I.b(R.drawable.menu_sort_date, ki6.M0(2131745704, null), new hl9(ml9Var, (byte) 4), false);
                I.b(R.drawable.menu_sort_number, ki6.M0(2131745702, null), new hl9(ml9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, nm.M(-8.0f));
                I.c0();
                break;
            case 8:
                ((xo9) this.b).s0((Context) this.c, view);
                break;
            case 9:
                l8a l8aVar2 = (l8a) this.b;
                Context context4 = (Context) this.c;
                if (l8aVar2.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    dx9 dx9Var = new dx9((Object) l8aVar2, (Object) zArr, (byte) 6);
                    Pattern pattern = qk.a;
                    if (context4 == null) {
                        l8aVar = l8aVar2;
                    } else {
                        int v0 = aje.v0(null, aje.d5, false);
                        int v02 = aje.v0(null, aje.b5, false);
                        aje.v0(null, aje.sj, false);
                        aje.v0(null, aje.wj, false);
                        aje.v0(null, aje.y8, false);
                        aje.v0(null, aje.A8, false);
                        aje.v0(null, aje.c6, false);
                        int v03 = aje.v0(null, aje.Bi, false);
                        int v04 = aje.v0(null, aje.xi, false);
                        int v05 = aje.v0(null, aje.zi, false);
                        i75 i75Var3 = new i75(context4, (wie) null);
                        ((dz0) i75Var3.b).x0 = false;
                        wy7 wy7Var = new wy7(context4, null);
                        wy7Var.setTextColor(v0);
                        wy7Var.setTextOffset(nm.M(10.0f));
                        wy7Var.setItemCount(5);
                        yj yjVar = new yj(context4, null);
                        yjVar.setItemCount(5);
                        yjVar.setTextColor(v0);
                        yjVar.setTextOffset(-nm.M(10.0f));
                        zj zjVar = new zj(context4, null);
                        zjVar.setItemCount(5);
                        zjVar.setTextColor(v0);
                        zjVar.setTextOffset(-nm.M(34.0f));
                        lj ljVar2 = new lj(context4, wy7Var, yjVar, zjVar, (byte) 4);
                        ljVar2.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context4);
                        ljVar2.addView(frameLayout, nqh.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context4);
                        textView.setText(ki6.M0(2131745082, null));
                        textView.setTextColor(v0);
                        du2.t(textView, 1, 20.0f);
                        frameLayout.addView(textView, nqh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new q8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context4);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        ljVar2.addView(linearLayout, nqh.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        yb ybVar = new yb(context4, (byte) 8);
                        linearLayout.addView(wy7Var, nqh.l(0.5f, 0, yv7.s4));
                        wy7Var.setMinValue(0);
                        wy7Var.setMaxValue(365);
                        wy7Var.setWrapSelectorWheel(false);
                        wy7Var.setFormatter(new sh((byte) 5));
                        ag agVar = new ag((Object) wy7Var, (Object) yjVar, (Object) zjVar, (byte) 2);
                        wy7Var.setOnValueChangedListener(agVar);
                        yjVar.setMinValue(0);
                        yjVar.setMaxValue(23);
                        linearLayout.addView(yjVar, nqh.l(0.2f, 0, yv7.s4));
                        yjVar.setFormatter(new sh((byte) 6));
                        yjVar.setOnValueChangedListener(agVar);
                        zjVar.setMinValue(0);
                        zjVar.setMaxValue(59);
                        zjVar.setValue(0);
                        zjVar.setFormatter(new sh((byte) 7));
                        linearLayout.addView(zjVar, nqh.l(0.3f, 0, yv7.s4));
                        zjVar.setOnValueChangedListener(agVar);
                        if (currentTimeMillis <= 0 || currentTimeMillis == 2147483646) {
                            l8aVar = l8aVar2;
                            ljVar = ljVar2;
                            i75Var = i75Var3;
                        } else {
                            i75Var = i75Var3;
                            long j4 = currentTimeMillis * 1000;
                            l8aVar = l8aVar2;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            ljVar = ljVar2;
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                zjVar.setValue(calendar.get(12));
                                yjVar.setValue(calendar.get(11));
                                wy7Var.setValue(timeInMillis);
                            }
                        }
                        qk.g(null, null, 0L, 0L, 0, wy7Var, yjVar, zjVar);
                        ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                        ybVar.setGravity(17);
                        ybVar.setTextColor(v03);
                        ybVar.setTextSize(1, 14.0f);
                        ybVar.setTypeface(nm.o());
                        int M = nm.M(8.0f);
                        ybVar.setBackgroundDrawable(aje.h0(M, M, M, M, v04, v05, v05));
                        ybVar.setText(ki6.M0(2131745084, null));
                        ljVar.addView(ybVar, nqh.t(-1, 48, 83, 16, 15, 16, 16));
                        i75 i75Var4 = i75Var;
                        i75Var2 = i75Var4;
                        ybVar.setOnClickListener(new oh(wy7Var, yjVar, zjVar, calendar, dx9Var, i75Var4, (byte) 1));
                        dz0 dz0Var = (dz0) i75Var2.b;
                        dz0Var.Q = ljVar;
                        dz0Var.show();
                        dz0Var.p0(v02);
                        dz0Var.E(v02);
                    }
                    yg ygVar = new yg(l8aVar, zArr, (byte) 14);
                    dz0 dz0Var2 = (dz0) i75Var2.b;
                    dz0Var2.J0 = ygVar;
                    dz0Var2.show();
                    l8aVar.x = dz0Var2;
                    l8aVar.a(false);
                    break;
                }
                break;
            case 10:
                iaa iaaVar = (iaa) this.b;
                a81 a81Var = (a81) this.c;
                HashSet hashSet2 = iaaVar.T1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = iaaVar.S1.l;
                        int size2 = arrayList4.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size2) {
                                Object obj7 = arrayList4.get(i2);
                                i2++;
                                dmcVar = (dmc) obj7;
                                int i3 = dmcVar.msg_id;
                                if ((i3 == 0 || i3 != longValue) && dmcVar.saved_id != longValue) {
                                }
                            } else {
                                dmcVar = null;
                            }
                        }
                        if (dmcVar != null) {
                            arrayList3.add(dmcVar);
                        }
                    }
                    a81Var.a(arrayList3);
                    iaaVar.dismiss();
                    break;
                }
                break;
            case 11:
                haa haaVar = (haa) this.b;
                gaa gaaVar = (gaa) this.c;
                f5b f5bVar = haaVar.c.S1;
                f5bVar.e = !f5bVar.e;
                gaaVar.run();
                f5bVar.k(true);
                break;
            case 12:
                laa laaVar = (laa) this.b;
                wt7 wt7Var = (wt7) this.c;
                if (laaVar.T1.g() != 0) {
                    wt7Var.a(new ArrayList(laaVar.U1.values()));
                    laaVar.dismiss();
                    break;
                }
                break;
            case 13:
                kca kcaVar = (kca) this.b;
                jl9 jl9Var = (jl9) this.c;
                v61 v61Var = kcaVar.o1;
                if (v61Var.h0 && !v61Var.U) {
                    nm.x1(kcaVar.l1);
                    v61Var.setLoading(true);
                    jl9Var.a(kcaVar.x1);
                    break;
                }
                break;
            case 14:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder2 = (AlertDialog$Builder) this.c;
                sessionsActivity.getClass();
                alertDialog$Builder2.a.M0.run();
                Integer num = (Integer) view.getTag();
                int i4 = num.intValue() == 0 ? 7 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? yv7.M2 : num.intValue() == 3 ? 365 : 0;
                lmd lmdVar = new lmd();
                lmdVar.authorization_ttl_days = i4;
                sessionsActivity.s = i4;
                m82 m82Var = sessionsActivity.a;
                if (m82Var != null) {
                    m82Var.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(lmdVar, new ag1(b));
                break;
            case 15:
                mta mtaVar = (mta) this.b;
                q7 q7Var = (q7) this.c;
                if (q7Var.getFilter().h) {
                    if (!q7Var.a.f) {
                        q7Var.setSelectedForDelete(true);
                        break;
                    } else {
                        mtaVar.X(q7Var.getFilter());
                        break;
                    }
                }
                break;
            case 16:
                xwa xwaVar = (xwa) this.b;
                wwa wwaVar = (wwa) this.c;
                String str3 = wwaVar.a;
                if (wwaVar.p0) {
                    if (DictationAsr.M()) {
                        DictationAsr.C0(str3);
                    } else {
                        DictationAsr.E0(str3, !DictationAsr.Q(str3));
                    }
                } else if (!wwaVar.r0) {
                    if (wwaVar.q0) {
                        DictationAsr.f0(str3);
                        if (DictationAsr.M()) {
                            DictationAsr.C0(str3);
                        } else {
                            DictationAsr.E0(str3, true);
                        }
                    } else {
                        DictationAsr.E(wwaVar.L, str3);
                    }
                }
                wwaVar.f();
                xwaVar.r0();
                break;
            case 17:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(s7b.S0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                break;
            case 18:
                gza gzaVar = (gza) this.b;
                ArrayList<fpc> arrayList5 = (ArrayList) this.c;
                bza bzaVar = gzaVar.i2;
                int i5 = gzaVar.t2;
                if (i5 != 2) {
                    if (i5 == 1) {
                        cza czaVar2 = new cza(bzaVar.getUpgradeBackdropAttribute(), bzaVar.getUpgradePatternAttribute(), bzaVar.getUpgradeImageViewAttribute());
                        gzaVar.n2 = czaVar2;
                        bzaVar.setPreviewAttributes(czaVar2);
                        gzaVar.X0(2);
                        break;
                    }
                } else {
                    bzaVar.setPreviewingAttributes(arrayList5);
                    gzaVar.X0(1);
                    break;
                }
                break;
            case 19:
                xb xbVar = (xb) this.b;
                cza czaVar3 = (cza) this.c;
                gza gzaVar2 = (gza) xbVar.U;
                int i6 = gzaVar2.t2;
                bza bzaVar2 = gzaVar2.i2;
                if (i6 == 1) {
                    gzaVar2.n2 = new cza(bzaVar2.getUpgradeBackdropAttribute(), bzaVar2.getUpgradePatternAttribute(), bzaVar2.getUpgradeImageViewAttribute());
                    gzaVar2.X0(2);
                }
                int i7 = gzaVar2.d2.s;
                cza czaVar4 = gzaVar2.n2;
                if (czaVar4 != null) {
                    rpc rpcVar = czaVar4.a;
                    tpc tpcVar = czaVar4.c;
                    xpc xpcVar = czaVar4.b;
                    if (i7 == 1) {
                        czaVar = new cza(czaVar3.a, xpcVar, tpcVar);
                    } else if (i7 == 2) {
                        czaVar = new cza(rpcVar, czaVar3.b, tpcVar);
                    } else if (i7 == 0) {
                        czaVar = new cza(rpcVar, xpcVar, czaVar3.c);
                    }
                }
                gzaVar2.n2 = czaVar;
                bzaVar2.setPreviewAttributes(czaVar);
                gzaVar2.Z0();
                break;
            case 20:
                ((c3b) this.b).v2((CharSequence) this.c);
                break;
            case 21:
                c3b c3bVar = (c3b) this.b;
                ni2 ni2Var = (ni2) this.c;
                boolean z2 = !c3bVar.B3;
                c3bVar.B3 = z2;
                ni2Var.c(z2, true);
                break;
            case 22:
                e21.w(((c3b) this.b).getContext(), ((kgd) this.c).fragment_listed_url, false);
                break;
            case 23:
                e21.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                break;
            case 24:
                f9b f9bVar = (f9b) this.b;
                x9b x9bVar = (x9b) this.c;
                z9b z9bVar = f9bVar.h0;
                z9bVar.getOrCreateStoryViewer().G(z9bVar.getParentActivity(), x9bVar.b(), z9bVar.G0, leb.a(z9bVar.W));
                break;
            case 25:
                j9b j9bVar = (j9b) this.b;
                jb6 jb6Var = (jb6) this.c;
                int i8 = j9bVar.c;
                k9b k9bVar = j9bVar.d;
                jp4 jp4Var = j9bVar.a;
                if (jp4Var.c) {
                    ArrayList arrayList6 = k9bVar.n;
                    nh0 nh0Var = k9bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size3) {
                            z = true;
                        } else if (i9 == i8 || !((j9b) arrayList6.get(i9)).a.c || !((j9b) arrayList6.get(i9)).a.b) {
                            i9++;
                        }
                    }
                    k9bVar.f();
                    if (!z) {
                        jp4Var.setChecked(!jp4Var.b);
                        jb6Var.n = jp4Var.b;
                        k9bVar.b.z();
                        if (k9bVar.r.c > 0 && i8 < nh0Var.d.size()) {
                            ((jb6) nh0Var.d.get(i8)).n = jp4Var.b;
                            nh0Var.z();
                            break;
                        }
                    } else {
                        nm.E3(jp4Var);
                        break;
                    }
                }
                break;
            case 26:
                mbb mbbVar = (mbb) this.b;
                m62 m62Var = (m62) this.c;
                jbb[] jbbVarArr = mbbVar.L;
                if (jbbVarArr != null && jbbVarArr.length != 0 && mbbVar.M != null && (j = mbbVar.j(mbbVar.r0, mbbVar.s0)) != null) {
                    m62Var.a(j);
                    break;
                }
                break;
            case 27:
                pcb pcbVar = (pcb) this.b;
                xab xabVar = (xab) this.c;
                my2.e().l(pcbVar.r.f2);
                my2.e().n(xabVar);
                break;
            case 28:
                zgb zgbVar = (zgb) this.b;
                oeb oebVar = (oeb) this.c;
                px3 px3Var = zgbVar.S1;
                try {
                    charSequence = ((ClipboardManager) zgbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(zgbVar.getContext());
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
                if (charSequence != null) {
                    px3Var.d.setText(charSequence.toString());
                    ox3 ox3Var = px3Var.d;
                    ox3Var.setSelection(0, ox3Var.getText().length());
                }
                oebVar.run();
                break;
            default:
                xjb xjbVar = (xjb) this.b;
                new jhb((Activity) this.c, xjbVar.c, true, xjbVar.B0, new iib(xjbVar, (byte) 21), xjbVar.a).show();
                break;
        }
    }
}
