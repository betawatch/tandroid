// default package

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wib implements CameraView.CameraViewDelegate, vd, bnc, ngb, gz7, vcd, shb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gkb b;

    public /* synthetic */ wib(gkb gkbVar, byte b) {
        this.a = b;
        this.b = gkbVar;
    }

    @Override // bnc
    public final void a(dj4 dj4Var) {
        pgb pgbVar;
        ju6 ju6Var;
        if (dj4Var == null || (pgbVar = this.b.L1) == null || (ju6Var = pgbVar.a1) == null) {
            return;
        }
        dj4Var.c(new wr3((Object) ju6Var, (byte) 3));
    }

    @Override // vcd
    public final void b(float f) {
        gkb gkbVar = this.b;
        ljb ljbVar = gkbVar.C0;
        if (ljbVar != null) {
            gkbVar.U1 = f;
            ljbVar.setZoom(f);
        }
        gkbVar.j0(true);
    }

    @Override // shb
    public final void d(final iib iibVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, xdb xdbVar, final n7b n7bVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = iibVar.b;
                gkb gkbVar = this.b;
                if (gkbVar.L1 != null) {
                    gkbVar.Y0.x(5, true);
                    gkbVar.L1.E0 = iibVar;
                    int i3 = gkbVar.c;
                    int i4 = mib.a;
                    SerializedData serializedData = new SerializedData(true);
                    mib.c(serializedData, iibVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    mib.c(serializedData2, iibVar);
                    xi7.s1(i3).a4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    pgb pgbVar = gkbVar.L1;
                    pgbVar.G0 = z3;
                    pgbVar.H0 = z2;
                    pgbVar.F0.clear();
                    gkbVar.L1.F0.addAll(arrayList);
                    pgb pgbVar2 = gkbVar.L1;
                    pgbVar2.l = true;
                    pgbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = gkbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            pgb pgbVar3 = (pgb) obj;
                            pgbVar3.E0 = iibVar;
                            ArrayList arrayList3 = pgbVar3.F0;
                            pgbVar3.G0 = z3;
                            pgbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            pgbVar3.l = true;
                            pgbVar3.v0 = inputPeer;
                        }
                    }
                    gkbVar.g(new xdb(gkbVar, xdbVar, (byte) 27));
                    break;
                }
                break;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final gkb gkbVar2 = this.b;
                c5f.b(strArr, strArr, new glc() { // from class: vib
                    @Override // glc
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        final gkb gkbVar3 = gkb.this;
                        int i5 = gkbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final n7b n7bVar2 = n7bVar;
                        if (!booleanValue) {
                            n7bVar2.run();
                            return;
                        }
                        ljb ljbVar = gkbVar3.C0;
                        if (ljbVar == null || ljbVar.isFrontface()) {
                            z5 = true;
                            z6 = true;
                        } else {
                            z6 = false;
                            z5 = true;
                        }
                        final TL_stories.TL_startLive tL_startLive = new TL_stories.TL_startLive();
                        tL_startLive.noforwards = z2 ^ z5;
                        TLRPC.InputPeer inputPeer2 = inputPeer;
                        tL_startLive.peer = inputPeer2 == null ? new TLRPC.TL_inputPeerSelf() : inputPeer2;
                        final long e = (inputPeer2 == null || (inputPeer2 instanceof TLRPC.TL_inputPeerSelf)) ? njc.h(i5).e() : gi3.m(inputPeer2);
                        tL_startLive.privacy_rules.addAll(iibVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() { // from class: yib
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                bm.f3(new v4b(gkb.this, tLObject, tL_startLive, z7, e, z6, tL_error, n7bVar2));
                            }
                        });
                    }
                });
                break;
        }
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        yv5 I0 = bm.I0(sbdVar, false);
        int i = I0.a;
        gkb gkbVar = this.b;
        gkbVar.Z = i;
        gkbVar.a0 = I0.b;
        gkbVar.b0 = I0.c;
        gkbVar.c0 = I0.d;
        gkbVar.n.requestLayout();
        return sbd.b;
    }

    @Override // ngb
    public final Bitmap j(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.L1.L.getAbsolutePath(), options);
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        pgb pgbVar = null;
        gkb gkbVar = this.b;
        switch (b) {
            case 1:
                gkbVar.getClass();
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    gkbVar.b.startActivity(intent);
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                pgb pgbVar2 = gkbVar.L1;
                if (pgbVar2 == null || pgbVar2.g || ((pgbVar2.n && !pgbVar2.u) || !pgbVar2.c)) {
                    pgbVar = pgbVar2;
                } else {
                    xi7.s1(gkbVar.c).O1().w.b(gkbVar.L1);
                    gkbVar.L1 = null;
                }
                if (pgbVar != null && (pgbVar.o || pgbVar.g || (pgbVar.n && !pgbVar.u))) {
                    gkbVar.p(true);
                    break;
                } else {
                    gkbVar.J(0, true);
                    break;
                }
            case 3:
                gkbVar.getClass();
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    gkbVar.b.startActivity(intent2);
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    gkbVar.b.startActivity(intent3);
                    break;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
            case 6:
                gkbVar.getClass();
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    gkbVar.b.startActivity(intent4);
                    break;
                } catch (Exception e4) {
                    mf4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = gkbVar.c;
                pgb pgbVar3 = gkbVar.L1;
                if (pgbVar3 != null) {
                    pgbVar3.D0 = xi7.s1(i2).m5();
                    gkbVar.W1 = !gkbVar.L1.c;
                    gkbVar.g(null);
                    gkbVar.j();
                    gkbVar.k();
                    gkbVar.x();
                    pgb pgbVar4 = gkbVar.L1;
                    pgbVar4.i(true);
                    pgbVar4.C0 = gkbVar.d1.getText();
                    gkbVar.L1 = null;
                    gkbVar.W(pgbVar4, true);
                    lt3 lt3Var = xi7.s1(i2).O1().w;
                    if (pgbVar4.c) {
                        lt3Var.d(pgbVar4);
                    } else {
                        ArrayList arrayList = lt3Var.b;
                        if (!pgbVar4.u) {
                            lt3Var.e(pgbVar4);
                            pgbVar4.b = Utilities.b.nextLong();
                            kt3 kt3Var = new kt3(pgbVar4);
                            arrayList.remove(pgbVar4);
                            arrayList.add(0, pgbVar4);
                            lt3Var.a(kt3Var);
                        }
                    }
                    gkbVar.J(0, true);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        gkb gkbVar = this.b;
        String B = gkbVar.B();
        if (TextUtils.equals(B, gkbVar.E())) {
            B = null;
        }
        gkbVar.e0(gkbVar.g0 == 0 ? B : null);
        wcd wcdVar = gkbVar.W0;
        if (wcdVar != null) {
            gkbVar.U1 = 0.0f;
            wcdVar.b(false, 0.0f);
        }
        gkbVar.m0(true);
    }
}
