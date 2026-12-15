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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yrb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yrb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        mo2 mo2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((sm3) this.b).a((TLRPC.TL_payments_checkedGiftCode) this.c);
                break;
            case 1:
                ((sm3) this.b).a((TLRPC.Chat) this.c);
                break;
            case 2:
                CharSequence charSequence = (CharSequence) this.b;
                hra hraVar = (hra) this.c;
                bm.g(charSequence);
                hraVar.run();
                break;
            case 3:
                vy0 vy0Var = (vy0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                vy0Var.dismiss();
                if (!zArr[0]) {
                    ij7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 4:
                y0c y0cVar = (y0c) this.b;
                Context context = (Context) this.c;
                if (y0cVar.getParentActivity() != null) {
                    rjd rjdVar = new rjd(y0cVar.getParentActivity(), (rxb) null);
                    ((vy0) rjdVar.a).u0 = false;
                    LinearLayout i2 = ms9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(fi6.M0(2131752071, null));
                    zu2.s(textView, vxb.d5, null, 1, 20.0f);
                    i2.addView(textView, x2f.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new y52((byte) 26));
                    ((vy0) rjdVar.a).N = i2;
                    ArrayList arrayList = new ArrayList();
                    int size = vxb.F.size();
                    while (b2 < size) {
                        uxb uxbVar = (uxb) vxb.F.get(b2);
                        TLRPC.TL_theme tL_theme = uxbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(uxbVar);
                        }
                        b2++;
                    }
                    kyb kybVar = new kyb(context, y0cVar, arrayList, new ArrayList(), rjdVar);
                    i2.addView(kybVar, x2f.k(0.0f, 7.0f, 0.0f, 1.0f, -1, ov7.d2));
                    kybVar.H1(y0cVar.fragmentView.getMeasuredWidth());
                    y0cVar.showDialog((vy0) rjdVar.a);
                    break;
                }
                break;
            case 5:
                lac lacVar = (lac) this.b;
                kt1 kt1Var = (kt1) this.c;
                lacVar.d();
                gw1 gw1Var = kt1Var.a;
                y7c g0 = y7c.g0(-gw1Var.l6, 0L);
                g0.E = gw1Var;
                gw1Var.presentFragment(g0);
                break;
            case 6:
                aec aecVar = (aec) this.b;
                kjc kjcVar = (kjc) this.c;
                aecVar.b2 = false;
                aecVar.N0();
                kjcVar.O(true);
                aecVar.y0();
                break;
            case 7:
                vdc vdcVar = (vdc) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = vdcVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(f73.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 8:
                it1 it1Var = (it1) this.b;
                ((o8) this.c).d(true);
                eec.a(it1Var.getContext(), it1Var.d);
                break;
            case 9:
                o61 o61Var = (o61) this.b;
                vy0 vy0Var2 = (vy0) this.c;
                if (o61Var.J > 0) {
                    bm.D3(3.0f, o61Var, null);
                    gy0.E.a();
                    break;
                } else {
                    vy0Var2.dismiss();
                    break;
                }
            case 10:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i3 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new rv9(undoView, (byte) 20), 2);
                break;
            case 11:
                ikc ikcVar = (ikc) this.b;
                File file = (File) this.c;
                Activity X = bm.X(ikcVar.getContext());
                if (X != null) {
                    bm.v2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    ikcVar.dismiss();
                    break;
                }
                break;
            case 12:
                rlc rlcVar = (rlc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = rlcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    rlcVar.d2.remove(l);
                }
                rlcVar.T0();
                rlcVar.Q1.b(true, hashSet, new llc(rlcVar, (byte) 5), null);
                rlcVar.b1(true, true);
                rlcVar.U0();
                break;
            case 13:
                final rlc rlcVar2 = (rlc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                q06 I = q06.I(rlcVar2.c, rlcVar2.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, fi6.M0(2131745235, null), new Runnable() { // from class: olc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        rlc rlcVar3 = rlcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = rlcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new gw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        kh0 kh0Var = new kh0();
                                        kh0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new gw1(bundle2), kh0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = rlcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            kh0 kh0Var2 = new kh0();
                                            kh0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), kh0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, fi6.M0(2131747428, null), new Runnable() { // from class: olc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        rlc rlcVar3 = rlcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = rlcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new gw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        kh0 kh0Var = new kh0();
                                        kh0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new gw1(bundle2), kh0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = rlcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            kh0 kh0Var2 = new kh0();
                                            kh0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), kh0Var2);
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
                ouc oucVar = (ouc) this.b;
                Activity activity = (Activity) this.c;
                rlc rlcVar3 = oucVar.N;
                if (rlcVar3 != null) {
                    rlcVar3.dismiss();
                    oucVar.N = null;
                }
                rlc rlcVar4 = new rlc(activity, oucVar.a, new r83());
                TLRPC.User user2 = oucVar.c;
                long j = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = oucVar.d;
                long[] jArr = {j, user3 != null ? user3.id : 0L};
                for (int i4 = 0; i4 < 2; i4++) {
                    rlcVar4.o2.add(Long.valueOf(jArr[i4]));
                }
                rlcVar4.a1(false, true);
                rlcVar4.p2 = new yq0((byte) 4);
                oucVar.N = rlcVar4;
                rlcVar4.show();
                break;
            case 17:
                boolean[] zArr2 = (boolean[]) this.b;
                dj2 dj2Var = (dj2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                dj2Var.c(z, true);
                break;
            case 18:
                fvc fvcVar = (fvc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        ouc.n((Activity) context2, fvcVar.N);
                        break;
                    }
                }
                break;
            case 19:
                xzc xzcVar = (xzc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    xzcVar.dismiss();
                    r4d r4dVar = new r4d();
                    r4dVar.o0(nftitem);
                    S.presentFragment(r4dVar);
                    break;
                }
                break;
            case 20:
                ki2 ki2Var = (ki2) this.b;
                ur7[] ur7VarArr = (ur7[]) this.c;
                ki2Var.run();
                ur7VarArr[0].dismiss();
                break;
            case 21:
                dj2 dj2Var2 = (dj2) this.b;
                TextView textView2 = (TextView) this.c;
                dj2Var2.c(!dj2Var2.b(), true);
                textView2.setVisibility(dj2Var2.b() ? 0 : 8);
                break;
            case 22:
                ((z4d) this.b).j0((Context) this.c);
                break;
            case 23:
                vy0 vy0Var3 = (vy0) this.b;
                gzc gzcVar = (gzc) this.c;
                vy0Var3.dismiss();
                gzcVar.run();
                break;
            case 24:
                vy0 vy0Var4 = (vy0) this.b;
                gzc gzcVar2 = (gzc) this.c;
                vy0Var4.dismiss();
                gzcVar2.run();
                break;
            default:
                o61 o61Var2 = (o61) this.b;
                int[] iArr = (int[]) this.c;
                if (!o61Var2.R && (mo2Var = c7d.d) != null) {
                    o61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] i5 = mo2Var.i();
                        ne4 ne4Var = new ne4(applicationContext, z55.c);
                        String str = (String) mo2Var.e;
                        ehd ehdVar = ne4Var.i;
                        xfe xfeVar = new xfe(ehdVar, str, "/tg-wear-auth/answer", i5);
                        ehdVar.b.d(0, xfeVar);
                        krd.a(xfeVar, xl5.f).addOnSuccessListener(new bd8((Object) mo2Var, (Object) o61Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new z6d(o61Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        o61Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}
