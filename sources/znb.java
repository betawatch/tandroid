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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class znb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ znb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rn2 rn2Var;
        final byte b = 1;
        final byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                ((wl3) this.b).a((TLRPC.Chat) this.c);
                break;
            case 1:
                CharSequence charSequence = (CharSequence) this.b;
                o2b o2bVar = (o2b) this.c;
                ol.g(charSequence);
                o2bVar.run();
                break;
            case 2:
                ky0 ky0Var = (ky0) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ky0Var.dismiss();
                if (!zArr[0]) {
                    yg7.e1().edit().putInt("showchattagsinfo", 0).apply();
                    zArr[0] = true;
                    break;
                }
                break;
            case 3:
                uwb uwbVar = (uwb) this.b;
                Context context = (Context) this.c;
                if (uwbVar.getParentActivity() != null) {
                    rfd rfdVar = new rfd(uwbVar.getParentActivity(), null);
                    ((ky0) rfdVar.a).u0 = false;
                    LinearLayout j = cn9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setText(of6.M0(2131752069, null));
                    ig4.w(textView, wtb.j5, null, 1, 20.0f);
                    j.addView(textView, sye.t(-1, -2, 51, 22, 12, 22, 4));
                    textView.setOnTouchListener(new swb((byte) 0));
                    ((ky0) rfdVar.a).N = j;
                    ArrayList arrayList = new ArrayList();
                    int size = wtb.F.size();
                    while (b2 < size) {
                        vtb vtbVar = (vtb) wtb.F.get(b2);
                        TLRPC.TL_theme tL_theme = vtbVar.G;
                        if (tL_theme == null || tL_theme.document != null) {
                            arrayList.add(vtbVar);
                        }
                        b2++;
                    }
                    lub lubVar = new lub(context, uwbVar, arrayList, new ArrayList(), rfdVar);
                    j.addView(lubVar, sye.k(0.0f, 7.0f, 0.0f, 1.0f, -1, ds7.d2));
                    lubVar.H1(uwbVar.fragmentView.getMeasuredWidth());
                    uwbVar.showDialog((ky0) rfdVar.a);
                    break;
                }
                break;
            case 4:
                k6c k6cVar = (k6c) this.b;
                ct1 ct1Var = (ct1) this.c;
                k6cVar.d();
                bw1 bw1Var = ct1Var.a;
                v3c f0 = v3c.f0(-bw1Var.l6, 0L);
                f0.E = bw1Var;
                bw1Var.presentFragment(f0);
                break;
            case 5:
                y9c y9cVar = (y9c) this.b;
                kfc kfcVar = (kfc) this.c;
                y9cVar.b2 = false;
                y9cVar.N0();
                kfcVar.O(true);
                y9cVar.y0();
                break;
            case 6:
                t9c t9cVar = (t9c) this.b;
                View.OnClickListener onClickListener = (View.OnClickListener) this.c;
                ImageView imageView = t9cVar.s;
                imageView.animate().rotation(imageView.getRotation() + 180.0f).setDuration(380L).setInterpolator(j63.h).start();
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 7:
                at1 at1Var = (at1) this.b;
                ((m8) this.c).d(true);
                dac.a(at1Var.getContext(), at1Var.d);
                break;
            case 8:
                a61 a61Var = (a61) this.b;
                ky0 ky0Var2 = (ky0) this.c;
                if (a61Var.J > 0) {
                    ol.B3(3.0f, a61Var, null);
                    vx0.E.a();
                    break;
                } else {
                    ky0Var2.dismiss();
                    break;
                }
            case 9:
                UndoView undoView = (UndoView) this.b;
                TLRPC.Message message = (TLRPC.Message) this.c;
                int i2 = UndoView.j0;
                undoView.d(1, true);
                TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
                tL_payments_getPaymentReceipt.msg_id = message.id;
                e eVar = undoView.s;
                tL_payments_getPaymentReceipt.peer = eVar.getMessagesController().m1(message.peer_id);
                eVar.getConnectionsManager().sendRequest(tL_payments_getPaymentReceipt, new hv9(undoView, (byte) 19), 2);
                break;
            case 10:
                igc igcVar = (igc) this.b;
                File file = (File) this.c;
                Activity X = ol.X(igcVar.getContext());
                if (X != null) {
                    ol.t2(file, "Telegram.apk", "application/vnd.android.package-archive", X, null, false);
                    igcVar.dismiss();
                    break;
                }
                break;
            case 11:
                shc shcVar = (shc) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                HashSet hashSet = shcVar.X1;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj = arrayList2.get(i);
                    i++;
                    Long l = (Long) obj;
                    l.getClass();
                    hashSet.remove(l);
                    shcVar.d2.remove(l);
                }
                shcVar.T0();
                shcVar.Q1.b(true, hashSet, new mhc(shcVar, (byte) 5), null);
                shcVar.b1(true, true);
                shcVar.U0();
                break;
            case 12:
                final shc shcVar2 = (shc) this.b;
                final TLRPC.User user = (TLRPC.User) this.c;
                by5 I = by5.I(shcVar2.c, shcVar2.H0, (View) view.getParent());
                I.b(R.drawable.profile_discuss, of6.M0(2131745316, null), new Runnable() { // from class: phc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.User user2 = user;
                        shc shcVar3 = shcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = shcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new bw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        yg0 yg0Var = new yg0();
                                        yg0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new bw1(bundle2), yg0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = shcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            yg0 yg0Var2 = new yg0();
                                            yg0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), yg0Var2);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, false);
                I.b(R.drawable.msg_openprofile, of6.M0(2131747500, null), new Runnable() { // from class: phc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        TLRPC.User user2 = user;
                        shc shcVar3 = shcVar2;
                        switch (b3) {
                            case 0:
                                if (user2 != null) {
                                    e eVar2 = shcVar3.n1;
                                    if (eVar2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putLong("user_id", user2.id);
                                        eVar2.presentFragment(new bw1(bundle));
                                        break;
                                    } else {
                                        e S = LaunchActivity.S();
                                        yg0 yg0Var = new yg0();
                                        yg0Var.a = true;
                                        if (S != null) {
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putLong("user_id", user2.id);
                                            S.showAsSheet(new bw1(bundle2), yg0Var);
                                            break;
                                        }
                                    }
                                }
                                break;
                            default:
                                if (user2 != null) {
                                    e eVar3 = shcVar3.n1;
                                    if (eVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putLong("user_id", user2.id);
                                        eVar3.presentFragment(new ProfileActivity(bundle3, null));
                                        break;
                                    } else {
                                        e S2 = LaunchActivity.S();
                                        if (S2 != null) {
                                            yg0 yg0Var2 = new yg0();
                                            yg0Var2.a = true;
                                            Bundle bundle4 = new Bundle();
                                            bundle4.putLong("user_id", user2.id);
                                            S2.showAsSheet(new ProfileActivity(bundle4, null), yg0Var2);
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
            case 13:
                ((VideoAds) this.b).lambda$show$2((VideoAds.CloseDrawable) this.c, view);
                break;
            case 14:
                ((VideoAds) this.b).lambda$show$18((TLRPC.TL_sponsoredMessage) this.c, view);
                break;
            case 15:
                pqc pqcVar = (pqc) this.b;
                Activity activity = (Activity) this.c;
                shc shcVar3 = pqcVar.N;
                if (shcVar3 != null) {
                    shcVar3.dismiss();
                    pqcVar.N = null;
                }
                shc shcVar4 = new shc(activity, pqcVar.a, new v73());
                TLRPC.User user2 = pqcVar.c;
                long j2 = user2 != null ? user2.id : 0L;
                TLRPC.User user3 = pqcVar.d;
                long[] jArr = {j2, user3 != null ? user3.id : 0L};
                for (int i3 = 0; i3 < 2; i3++) {
                    shcVar4.o2.add(Long.valueOf(jArr[i3]));
                }
                shcVar4.a1(false, true);
                shcVar4.p2 = new mq0((byte) 4);
                pqcVar.N = shcVar4;
                shcVar4.show();
                break;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                ii2 ii2Var = (ii2) this.c;
                boolean z = !zArr2[0];
                zArr2[0] = z;
                ii2Var.c(z, true);
                break;
            case 17:
                grc grcVar = (grc) this.b;
                Context context2 = (Context) this.c;
                if (context2 instanceof LaunchActivity) {
                    if (a.x) {
                        Intent intent = new Intent(context2, (Class<?>) LaunchActivity.class);
                        intent.setAction("voip");
                        context2.startActivity(intent);
                        break;
                    } else {
                        pqc.n((Activity) context2, grcVar.N);
                        break;
                    }
                }
                break;
            case 18:
                vvc vvcVar = (vvc) this.b;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.c;
                e S = LaunchActivity.S();
                if (S != null) {
                    vvcVar.dismiss();
                    r0d r0dVar = new r0d();
                    r0dVar.n0(nftitem);
                    S.presentFragment(r0dVar);
                    break;
                }
                break;
            case 19:
                xl1 xl1Var = (xl1) this.b;
                lp7[] lp7VarArr = (lp7[]) this.c;
                xl1Var.run();
                lp7VarArr[0].dismiss();
                break;
            case 20:
                ii2 ii2Var2 = (ii2) this.b;
                TextView textView2 = (TextView) this.c;
                ii2Var2.c(!ii2Var2.b(), true);
                textView2.setVisibility(ii2Var2.b() ? 0 : 8);
                break;
            case 21:
                ((y0d) this.b).i0((Context) this.c);
                break;
            case 22:
                ky0 ky0Var3 = (ky0) this.b;
                fvc fvcVar = (fvc) this.c;
                ky0Var3.dismiss();
                fvcVar.run();
                break;
            case 23:
                ky0 ky0Var4 = (ky0) this.b;
                fvc fvcVar2 = (fvc) this.c;
                ky0Var4.dismiss();
                fvcVar2.run();
                break;
            case 24:
                ky0 ky0Var5 = (ky0) this.b;
                fvc fvcVar3 = (fvc) this.c;
                ky0Var5.dismiss();
                if (fvcVar3 != null) {
                    fvcVar3.run();
                    break;
                }
                break;
            default:
                a61 a61Var2 = (a61) this.b;
                int[] iArr = (int[]) this.c;
                if (!a61Var2.R && (rn2Var = a3d.d) != null) {
                    a61Var2.setLoading(true);
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] k = rn2Var.k();
                        id4 id4Var = new id4(applicationContext, p35.c);
                        String str = (String) rn2Var.e;
                        fdd fddVar = id4Var.i;
                        ybe ybeVar = new ybe(fddVar, str, "/tg-wear-auth/answer", k);
                        fddVar.b.d(0, ybeVar);
                        lnd.a(ybeVar, jj5.f).addOnSuccessListener(new n98((Object) rn2Var, (Object) a61Var2, (Object) iArr, (byte) 25)).addOnFailureListener(new y2d(a61Var2, (byte) 0));
                        break;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        a61Var2.setLoading(false);
                    }
                }
                break;
        }
    }
}
