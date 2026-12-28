// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.SparseIntArray;
import android.view.View;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zg3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((ah3) ((fj2) this.b).c).i.e((edf) this.c);
                break;
            case 1:
                Callable callable = (Callable) this.b;
                nh3 nh3Var = (nh3) ((ae3) this.c).b;
                try {
                    nh3Var.k(callable.call());
                    break;
                } catch (Exception e) {
                    nh3Var.l(e);
                    return;
                }
            case 2:
                ((zm3) this.b).m4((ppb) this.c);
                break;
            case 3:
                zm3 zm3Var = (zm3) this.b;
                dz0[] dz0VarArr = (dz0[]) this.c;
                dz0 dz0Var = dz0VarArr[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                    dz0VarArr[0] = null;
                }
                nm.i3(new bk3(zm3Var, (byte) 27), 300L);
                break;
            case 4:
                zm3 zm3Var2 = (zm3) this.b;
                zm3Var2.getMessagesController().c((ArrayList) this.c, (zm3Var2.b3 == 0 && zm3Var2.d3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 5:
                kl3 kl3Var = (kl3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                zm3 zm3Var3 = kl3Var.a;
                zm3Var3.M2 = null;
                ana anaVar = zm3Var3.L2;
                if (anaVar != null && anaVar.h) {
                    anaVar.e(charSequence, false);
                    break;
                }
                break;
            case 6:
                yl3 yl3Var = (yl3) this.b;
                e[] eVarArr = (e[]) this.c;
                yl3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 7:
                qm3 qm3Var = (qm3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                zm3 zm3Var4 = qm3Var.b;
                boolean z = zm3Var4.Q4(zm3Var4.i0[0]) && !zm3Var4.X1;
                zm3Var4.c5(true, true);
                zm3Var4.P2();
                if (z && zm3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((yxb) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = zm3Var4.W1.size() - 1; size >= 0; size--) {
                        yxb yxbVar = (yxb) zm3Var4.W1.get(size);
                        if (!(yxbVar instanceof kyb) && hashSet.contains(Long.valueOf(yxbVar.id)) && zm3Var4.P4(zm3Var4.i0[0], yxbVar)) {
                            zm3Var4.W1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        zm3Var4.i0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((yxb) arrayList.get(i2)).id;
                    yxb yxbVar2 = (yxb) arrayList.get(i2);
                    if (zm3Var4.getMessagesController().z2(j2) || zm3Var4.getMessagesController().G2(j2)) {
                        gj7 messagesController = zm3Var4.getMessagesController();
                        xl7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new ng2((Object) messagesStorage, j, (Object) new cg7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    zm3Var4.getMessagesController().B3(j, 0L);
                    int i3 = yxbVar2.top_message;
                    zm3Var4.getMessagesController().w3(j, i3, i3, yxbVar2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 8:
                ((qm3) this.b).b((ni7) this.c);
                break;
            case 9:
                qn3 qn3Var = (qn3) this.b;
                TLObject tLObject = (TLObject) this.c;
                nn3 nn3Var = qn3Var.b;
                ArrayList arrayList2 = qn3Var.h;
                int i4 = qn3Var.a;
                if (tLObject instanceof h6d) {
                    h6d h6dVar = (h6d) tLObject;
                    gj7.w1(i4).q4(h6dVar.users, false);
                    xl7.b0(i4).r1(h6dVar.users, null, false, true);
                    arrayList2.addAll(h6dVar.users);
                    String str = h6dVar.next_offset;
                    qn3Var.g = str;
                    qn3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    qn3Var.f = currentTimeMillis;
                    if (!qn3Var.i) {
                        qn3Var.i = true;
                        String str2 = qn3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = fhg.f(i5, 1, ((qzc) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        xl7 b0 = xl7.b0(i4);
                        b0.a.b(new mg7((Object) qn3Var, (Object) b0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    qn3Var.c = false;
                    nn3Var.run();
                    break;
                } else {
                    qn3Var.g = null;
                    qn3Var.e = true;
                    qn3Var.c = false;
                    nn3Var.run();
                    break;
                }
            case 10:
                xo3 xo3Var = (xo3) this.b;
                View view = (View) this.c;
                xo3Var.q0 = false;
                xo3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 11:
                i5a i5aVar = (i5a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = i5aVar.w0;
                ArrayList arrayList4 = i5aVar.O;
                i5aVar.W = 0;
                if (tLObject2 instanceof o7d) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        i5aVar.f();
                        break;
                    }
                } else if (tLObject2 instanceof n7d) {
                    n7d n7dVar = (n7d) tLObject2;
                    gj7.w1(i6).q4(n7dVar.users, true);
                    gj7.w1(i6).j4(n7dVar.chats, true);
                    arrayList4.addAll(n7dVar.peers);
                    i5aVar.f();
                    break;
                }
                break;
            case 12:
                i5a i5aVar2 = (i5a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                i5aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    xl7.b0(i5aVar2.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 13:
                ((dp3) this.b).b((ArrayList) this.c);
                break;
            case 14:
                ((fp3) this.b).d(null, ((yad) this.c).result_text.text);
                break;
            case 15:
                boolean[] zArr = (boolean[]) this.b;
                ifb ifbVar = (ifb) this.c;
                xp3[] xp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    ifbVar.a(null, null, true);
                    break;
                }
                break;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                wp3 wp3Var = (wp3) this.c;
                xp3[] xp3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    wp3Var.a(null, null, true);
                    break;
                }
                break;
            case 17:
                dq3 dq3Var = (dq3) this.b;
                lr3 lr3Var = (lr3) this.c;
                byte[] bArr = new byte[3200];
                while (!dq3Var.d) {
                    int read = dq3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            tg4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        dq3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        lr3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 18:
                ((mq3) this.b).b((gp3) this.c);
                break;
            case 19:
                mq3 mq3Var = (mq3) this.b;
                qr3 qr3Var = (qr3) this.c;
                if (mq3Var.J == qr3Var && mq3Var.r == 1) {
                    qr3Var.o();
                    break;
                }
                break;
            case 20:
                ((mg2) this.b).a((gp3) this.c);
                break;
            case 21:
                nm.h3(new k23(this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                break;
            case 22:
                qr3 qr3Var2 = (qr3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!qr3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 23:
                ks3 ks3Var = (ks3) this.b;
                js3 js3Var = (js3) this.c;
                ks3Var.g--;
                SparseIntArray sparseIntArray = ks3Var.b;
                int i10 = sparseIntArray.get(js3Var.index) - 1;
                int i11 = js3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    ks3Var.c.remove(js3Var);
                    ks3Var.a.add(js3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 24:
                zw3 zw3Var = (zw3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(nm.M(26.0f), nm.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                nm.h3(new zg3(zw3Var, decodeFile, (byte) 25));
                break;
            case 25:
                ((zw3) this.b).setImage((Bitmap) this.c);
                break;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                Canvas canvas2 = (Canvas) this.c;
                Field field = EditTextBoldCursor.I1;
                editTextBoldCursor.s0.draw(canvas2);
                break;
            case 27:
                ((EglRenderer) this.b).lambda$releaseEglSurface$4((Runnable) this.c);
                break;
            case 28:
                ((EglRenderer) this.b).lambda$release$0((CountDownLatch) this.c);
                break;
            default:
                rz3 rz3Var = (rz3) this.b;
                xa7 xa7Var = (xa7) this.c;
                yv1 yv1Var = rz3Var.a;
                tcb tcbVar = new tcb(yv1Var.getParentActivity(), rz3Var.a, xa7.o1(xa7Var.k), null, yv1Var.e0, yv1Var.getResourceProvider());
                boolean g8 = yv1Var.g8();
                tcbVar.j0 = g8;
                tcbVar.h = g8;
                yv1Var.showDialog(tcbVar);
                break;
        }
    }
}
