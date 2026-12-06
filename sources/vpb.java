// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vpb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vpb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        vn2 vn2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((cm3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                break;
            case 1:
                ((cm3) this.b).a((TLRPC.Chat) this.c);
                break;
            case 2:
                CharSequence charSequence = (CharSequence) this.b;
                yza yzaVar = (yza) this.c;
                ul.g(charSequence);
                yzaVar.run();
                break;
            case 3:
                qy0 qy0Var = (qy0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                qy0Var.dismiss();
                if (!zArr[0]) {
                    qh7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 4:
                syb sybVar = (syb) this.b;
                Context context = (Context) this.c;
                if (sybVar.getParentActivity() != null) {
                    in6 in6Var = new in6(sybVar.getParentActivity(), null);
                    ((qy0) in6Var.a).u0 = false;
                    LinearLayout j = to9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(fg6.M0(2131752070, null));
                    xg4.w(textView, svb.j5, null, 1, 20.0f);
                    j.addView(textView, n0f.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new qyb((byte) 0));
                    ((qy0) in6Var.a).N = j;
                    ArrayList arrayList = new ArrayList();
                    int size = svb.F.size();
                    while (b2 < size) {
                        rvb rvbVar = (rvb) svb.F.get(b2);
                        TLRPC.TL_theme tL_theme = rvbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(rvbVar);
                        }
                        b2++;
                    }
                    hwb hwbVar = new hwb(context, sybVar, arrayList, new ArrayList(), in6Var);
                    j.addView(hwbVar, n0f.k(0.0f, 7.0f, 0.0f, 1.0f, -1, yt7.d2));
                    hwbVar.H1(sybVar.fragmentView.getMeasuredWidth());
                    sybVar.showDialog((qy0) in6Var.a);
                    break;
                }
                break;
            case 5:
                f8c f8cVar = (f8c) this.b;
                it1 it1Var = (it1) this.c;
                f8cVar.d();
                gw1 gw1Var = it1Var.a;
                r5c f0 = r5c.f0(-gw1Var.l6, 0L);
                f0.E = gw1Var;
                gw1Var.presentFragment(f0);
                break;
            case 6:
                tbc tbcVar = (tbc) this.b;
                hhc hhcVar = (hhc) this.c;
                tbcVar.b2 = false;
                tbcVar.N0();
                hhcVar.O(true);
                tbcVar.y0();
                break;
            case 7:
                obc obcVar = (obc) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = obcVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(n63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                gt1 gt1Var = (gt1) this.b;
                ((o8) this.c).d(true);
                xbc.a(gt1Var.getContext(), gt1Var.d);
                break;
            case 9:
                g61 g61Var = (g61) this.b;
                qy0 qy0Var2 = (qy0) this.c;
                if (g61Var.J > 0) {
                    ul.C3(3.0f, g61Var, null);
                    by0.E.a();
                    break;
                } else {
                    qy0Var2.dismiss();
                    break;
                }
            case 10:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new yt9(undoView, (byte) 20), 2);
                break;
            case 11:
                fic ficVar = (fic) this.b;
                File file = (File) this.c;
                Activity X = ul.X(ficVar.getContext());
                if (X != null) {
                    ul.u2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    ficVar.dismiss();
                    break;
                }
                break;
            case 12:
                pjc pjcVar = (pjc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = pjcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    pjcVar.d2.remove(l);
                }
                pjcVar.T0();
                pjcVar.Q1.b(true, hashSet, new jjc(pjcVar, (byte) 5), null);
                pjcVar.b1(true, true);
                pjcVar.U0();
                break;
            case 13:
                final pjc pjcVar2 = (pjc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                sy5 I = sy5.I(pjcVar2.c, pjcVar2.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, fg6.M0(2131745274, null), new Runnable() { // from class: mjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        pjc pjcVar3 = pjcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = pjcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new gw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        eh0 eh0Var = new eh0();
                                        eh0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new gw1(bundle2), eh0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = pjcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            eh0 eh0Var2 = new eh0();
                                            eh0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), eh0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, fg6.M0(2131747461, null), new Runnable() { // from class: mjc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        pjc pjcVar3 = pjcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = pjcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new gw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        eh0 eh0Var = new eh0();
                                        eh0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new gw1(bundle2), eh0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = pjcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            eh0 eh0Var2 = new eh0();
                                            eh0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), eh0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.c0();
                break;
            case 14:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                break;
            case 15:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                break;
            case 16:
                msc mscVar = (msc) this.b;
                Activity activity = (Activity) this.c;
                pjc pjcVar3 = mscVar.N;
                if (pjcVar3 != null) {
                    pjcVar3.dismiss();
                    mscVar.N = null;
                }
                pjc pjcVar4 = new pjc(activity, mscVar.a, new a83());
                TLRPC.User user2 = mscVar.c;
                long j2 = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = mscVar.d;
                long[] jArr = {j2, user3 != null ? user3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    pjcVar4.o2.add(Long.valueOf(jArr[i3]));
                }
                pjcVar4.a1(false, true);
                pjcVar4.p2 = new sq0((byte) 4);
                mscVar.N = pjcVar4;
                pjcVar4.show();
                break;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                ni2 ni2Var = (ni2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ni2Var.c(z, true);
                break;
            case 18:
                dtc dtcVar = (dtc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        msc.n((Activity) context2, dtcVar.N);
                        break;
                    }
                }
                break;
            case 19:
                uxc uxcVar = (uxc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    uxcVar.dismiss();
                    m2d m2dVar = new m2d();
                    m2dVar.n0(nftitem);
                    S.presentFragment(m2dVar);
                    break;
                }
                break;
            case 20:
                dm1 dm1Var = (dm1) this.b;
                dq7[] dq7VarArr = (dq7[]) this.c;
                dm1Var.run();
                dq7VarArr[0].dismiss();
                break;
            case 21:
                ni2 ni2Var2 = (ni2) this.b;
                TextView textView2 = (TextView) this.c;
                ni2Var2.c(!ni2Var2.b(), true);
                textView2.setVisibility(ni2Var2.b() ? 0 : 8);
                break;
            case 22:
                ((u2d) this.b).i0((Context) this.c);
                break;
            case 23:
                qy0 qy0Var3 = (qy0) this.b;
                dxc dxcVar = (dxc) this.c;
                qy0Var3.dismiss();
                dxcVar.run();
                break;
            case 24:
                qy0 qy0Var4 = (qy0) this.b;
                dxc dxcVar2 = (dxc) this.c;
                qy0Var4.dismiss();
                dxcVar2.run();
                break;
            case 25:
                qy0 qy0Var5 = (qy0) this.b;
                dxc dxcVar3 = (dxc) this.c;
                qy0Var5.dismiss();
                if (dxcVar3 != null) {
                    dxcVar3.run();
                    break;
                }
                break;
            default:
                g61 g61Var2 = (g61) this.b;
                int[] iArr = (int[]) this.c;
                if (!g61Var2.R && (vn2Var = x4d.d) != null) {
                    g61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] k = vn2Var.k();
                        wd4 wd4Var = new wd4(applicationContext, f45.c);
                        String str = (String) vn2Var.e;
                        afd afdVar = wd4Var.i;
                        tde tdeVar = new tde(afdVar, str, "/tg-wear-auth/answer", k);
                        afdVar.b.d(0, tdeVar);
                        gpd.a(tdeVar, zj5.f).addOnSuccessListener(new db8((Object) vn2Var, (Object) g61Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new v4d(g61Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        if4.g(e, true);
                        g61Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}
