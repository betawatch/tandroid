// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.EditText;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class zf implements td, pc6, xr5, a47, d47, ek7, ov2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zf(ik ikVar, int i, long j, long j2) {
        this.a = (byte) 2;
        this.d = ikVar;
        this.c = i;
        this.b = j;
    }

    @Override // ek7
    public final void a(String str) {
        ((oqa) this.d).J0(this.c, str, this.b);
    }

    @Override // ov2
    public final void accept(Object obj) {
        kmb kmbVar = (kmb) this.d;
        s63 s63Var = (s63) obj;
        kmbVar.h.getClass();
        byte[] k3 = lff.k3(s63Var.a, s63Var.c);
        r48 r48Var = kmbVar.c;
        r48Var.L(k3.length, k3);
        kmbVar.a.e(k3.length, r48Var);
        long j = s63Var.b;
        or4 or4Var = kmbVar.h;
        long j2 = this.b;
        if (j == -9223372036854775807L) {
            u4f.p(or4Var.y == Long.MAX_VALUE);
        } else {
            long j3 = or4Var.y;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        kmbVar.a.a(j2, this.c | 1, k3.length, 0, null);
    }

    @Override // a47
    public final void c(in8 in8Var, l17 l17Var) {
        g47 g47Var = (g47) this.d;
        in8Var.p(g47Var.f(l17Var, in8Var, this.c), this.b);
    }

    @Override // pc6
    public final void invoke(Object obj) {
        ((jk) obj).n((ik) this.d, this.c, this.b);
    }

    @Override // d47
    public final Object m(m27 m27Var, l17 l17Var, int i) {
        long j;
        try {
            ys5 a = j41.a((IBinder) this.d);
            vs5 p = ys5.p();
            for (int i2 = 0; i2 < a.size(); i2++) {
                Bundle bundle = (Bundle) a.get(i2);
                bundle.getClass();
                p.c(tx6.a(l17Var.c, bundle));
            }
            ig9 f = p.f();
            int i3 = this.c;
            if (i3 == -1) {
                m27Var.t();
                i3 = m27Var.t.l0();
                m27Var.t();
                j = m27Var.t.k();
            } else {
                j = this.b;
            }
            return m27Var.o(l17Var, f, i3, j);
        } catch (RuntimeException e) {
            vnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            return yve.b(e);
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        long j = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj;
                if (j > 0) {
                    TLRPC.UserFull Y1 = qh7.s1(i2).Y1(uic.h(i2).e());
                    String trim = editText.getText().toString().replace("\n", " ").replaceAll(" +", " ").trim();
                    if (Y1 != null) {
                        String str = Y1.about;
                        if ((str != null ? str : "").equals(trim)) {
                            ul.v1(editText);
                            wdVar.dismiss();
                            break;
                        } else {
                            Y1.about = trim;
                            yt7.f(i2).k(70, Long.valueOf(j), Y1);
                        }
                    }
                    TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                    updateprofile.about = trim;
                    updateprofile.flags |= 4;
                    yt7.e().k(yt7.U4, 2, Long.valueOf(j));
                    ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new sg2(b2), 2);
                } else {
                    long j2 = -j;
                    TLRPC.ChatFull N0 = qh7.s1(i2).N0(j2);
                    String obj2 = editText.getText().toString();
                    if (N0 != null) {
                        String str2 = N0.about;
                        if ((str2 != null ? str2 : "").equals(obj2)) {
                            ul.v1(editText);
                            wdVar.dismiss();
                            break;
                        } else {
                            N0.about = obj2;
                            yt7 f = yt7.f(i2);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, N0, 0, bool, bool);
                        }
                    }
                    yt7.e().k(yt7.U4, 2, Long.valueOf(j));
                    qh7 s1 = qh7.s1(i2);
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = s1.j1(-j2);
                    tL_messages_editChatAbout.about = obj2;
                    s1.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new ua5(s1, N0, obj2, (byte) 20), 64);
                }
                wdVar.dismiss();
                break;
            default:
                Runnable runnable = (Runnable) obj;
                SharedPreferences.Editor edit = qh7.s1(uic.t0).Z3.edit();
                if (j != 0) {
                    edit.putInt("color_" + j, 0);
                } else if (i2 == 1) {
                    edit.putInt("MessagesLed", 0);
                } else if (i2 == 0) {
                    edit.putInt("GroupLed", 0);
                } else if (i2 == 3) {
                    edit.putInt("StoriesLed", 0);
                } else if (i2 == 5 || i2 == 4) {
                    edit.putInt("ReactionsLed", 0);
                } else {
                    edit.putInt("ChannelLed", 0);
                }
                edit.commit();
                runnable.run();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // xr5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        List list;
        Bitmap bitmap;
        mkc mkcVar = (mkc) this.d;
        int i = this.c;
        long j = this.b;
        vr5 p = imageReceiver.p();
        vr5 u = imageReceiver.u();
        if (!z || p == null) {
            return;
        }
        if (u != null) {
            Drawable drawable = u.d;
            if (drawable instanceof r3d) {
                list = ((r3d) drawable).a;
                bitmap = p.c;
                if (bitmap == null) {
                    Drawable drawable2 = p.d;
                    if (drawable2 instanceof BitmapDrawable) {
                        bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    }
                }
                mkcVar.a(new j3d(bitmap, 0, list));
                vg2.e(i);
                vg2.s.b(new rg2(j, bitmap, (byte) 0));
            }
        }
        list = null;
        bitmap = p.c;
        if (bitmap == null) {
        }
        mkcVar.a(new j3d(bitmap, 0, list));
        vg2.e(i);
        vg2.s.b(new rg2(j, bitmap, (byte) 0));
    }

    public /* synthetic */ zf(long j, int i, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ zf(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ zf(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
    }
}
