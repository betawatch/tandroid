// default package

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.cast.CastDevice;
import j$.util.Objects;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class yk2 implements hra, tf2, iy9, gb3, sm9 {
    public static volatile yk2 d;
    public static final int[] e = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final bt7 f = new bt7();
    public static final Object h = new Object();
    public static int n;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public yk2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                break;
            case 10:
                this.b = new y2a((byte) 12);
                this.c = new SparseIntArray();
                break;
            case 11:
                break;
            case 22:
                this.b = new HashSet();
                break;
            default:
                nf1 c = nf1.c(a.b);
                dz1 dz1Var = new dz1((byte) 15);
                c.getClass();
                mif.e("Must be called from the main thread.");
                gra graVar = c.c;
                graVar.getClass();
                try {
                    t0e t0eVar = graVar.a;
                    bwd bwdVar = new bwd(dz1Var);
                    Parcel R = t0eVar.R();
                    l6e.d(R, bwdVar);
                    t0eVar.V(R, 4);
                } catch (RemoteException e2) {
                    gra.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", t0e.class.getSimpleName());
                }
                this.b = new p97((byte) 26);
                gra b2 = c.b();
                this.c = b2;
                b2.a(this);
                e0(b2.c());
                break;
        }
    }

    public static yk2 A() {
        yk2 yk2Var;
        yk2 yk2Var2 = d;
        if (yk2Var2 != null) {
            return yk2Var2;
        }
        synchronized (yk2.class) {
            yk2Var = d;
            if (yk2Var == null) {
                yk2Var = new yk2((byte) 0);
                d = yk2Var;
            }
        }
        return yk2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x003c, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0075, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0068, code lost:
    
        if (r11 != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0094, code lost:
    
        if (r10 != (-1)) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean G(h34 h34Var, Editable editable, int i, int i2, boolean z) {
        int min;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int max = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (max == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart >= 0) {
                                    char charAt = editable.charAt(selectionStart);
                                    if (z2) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt)) {
                                        max--;
                                    } else {
                                        if (Character.isHighSurrogate(charAt)) {
                                            break loop0;
                                        }
                                        z2 = true;
                                    }
                                } else if (!z2) {
                                    selectionStart = 0;
                                }
                            }
                            max--;
                        }
                    }
                    selectionStart = -1;
                    int max2 = Math.max(i2, 0);
                    min = editable.length();
                    if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (max2 == 0) {
                                    min = selectionEnd;
                                    break loop2;
                                }
                                if (selectionEnd < min) {
                                    char charAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt2)) {
                                        max2--;
                                        selectionEnd++;
                                    } else {
                                        if (Character.isLowSurrogate(charAt2)) {
                                            break loop2;
                                        }
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                }
                            }
                            max2--;
                            selectionEnd++;
                        }
                    }
                    min = -1;
                    if (selectionStart != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    min = Math.min(selectionEnd + i2, editable.length());
                }
                vqc[] vqcVarArr = (vqc[]) editable.getSpans(selectionStart, min, vqc.class);
                if (vqcVarArr != null && vqcVarArr.length > 0) {
                    for (vqc vqcVar : vqcVarArr) {
                        int spanStart = editable.getSpanStart(vqcVar);
                        int spanEnd = editable.getSpanEnd(vqcVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    h34Var.beginBatchEdit();
                    editable.delete(max3, min2);
                    h34Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static yk2 g(Context context) {
        FileChannel fileChannel;
        FileLock fileLock;
        try {
            fileChannel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLock = fileChannel.lock();
            } catch (IOException | Error | OverlappingFileLockException e2) {
                e = e2;
                fileLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e3) {
            e = e3;
            fileChannel = null;
            fileLock = null;
        }
        try {
            return new yk2((Object) fileChannel, (Object) fileLock, (byte) 19);
        } catch (IOException e4) {
            e = e4;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                }
            }
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused2) {
                }
            }
            return null;
        } catch (Error e5) {
            e = e5;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        } catch (OverlappingFileLockException e6) {
            e = e6;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        }
    }

    public static boolean l(Editable editable, KeyEvent keyEvent, boolean z) {
        vqc[] vqcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (vqcVarArr = (vqc[]) editable.getSpans(selectionStart, selectionEnd, vqc.class)) != null && vqcVarArr.length > 0) {
                for (vqc vqcVar : vqcVarArr) {
                    int spanStart = editable.getSpanStart(vqcVar);
                    int spanEnd = editable.getSpanEnd(vqcVar);
                    if (z) {
                        if (spanStart == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart && selectionStart < spanEnd) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                    } else {
                        if (spanEnd == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart) {
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // tf2
    public final void B(int i) {
        ((y56) this.b).v();
        zw1 zw1Var = (zw1) this.c;
        if (i != 0) {
            zw1Var.getNotificationsController().H(zw1Var.o6, i, zw1Var.c());
            if (d51.a(zw1Var)) {
                d51.z(zw1Var, 5, i, zw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (zw1Var.getMessagesController().p2(zw1Var.o6, zw1Var.c(), null)) {
            zw1Var.Nc(true);
        }
        if (d51.a(zw1Var)) {
            d51.z(zw1Var, 4, i, zw1Var.getResourceProvider()).j();
        }
    }

    @Override // hra
    public final void C(aqa aqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((rf1) aqaVar).a() + " " + i);
    }

    @Override // iy9
    public final void D(mm0 mm0Var) {
        ta2 ta2Var = (ta2) this.c;
        d42 d42Var = ta2Var.d;
        e eVar = d42Var.n1;
        if (eVar == null || mm0Var == null || !(mm0Var.b instanceof TL_iv.pageBlockMap) || !cm.K1(eVar)) {
            return;
        }
        d42 d42Var2 = new d42(ta2Var.getContext(), d42Var.n1, false, false, false, null);
        d42Var2.g3 = new e4g((byte) 15);
        d42Var2.T0 = true;
        d42Var2.E2.setVisibility(8);
        d42Var2.y4 = new df((Object) ta2Var, (Object) mm0Var, (Object) d42Var2, (byte) 26);
        d42Var2.u0();
        d42Var2.show();
    }

    @Override // iy9
    public final void E(int i) {
        ta2 ta2Var = (ta2) this.c;
        ta2Var.d.q1(ta2Var, i);
        ta2Var.x0();
        ta2Var.s0();
    }

    @Override // hra
    public final void F(aqa aqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((rf1) aqaVar).a() + " " + i);
    }

    public final boolean H(CharSequence charSequence, int i, int i2, l34 l34Var) {
        if (l34Var.c == 0) {
            vf3 vf3Var = (vf3) this.c;
            hs7 b = l34Var.b();
            int a = b.a(8);
            if (a != 0) {
                b.b.getShort(a + b.a);
            }
            vf3Var.getClass();
            ThreadLocal threadLocal = vf3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = vf3Var.a;
            String sb2 = sb.toString();
            int i3 = ja8.a;
            l34Var.c = textPaint.hasGlyph(sb2) ? (byte) 2 : (byte) 1;
        }
        return l34Var.c == 2;
    }

    public final boolean I() {
        return ((xk2) ((p97) this.b).d) != null;
    }

    @Override // iy9
    public final void J(jy9 jy9Var, View view) {
        ta2 ta2Var = (ta2) this.c;
        y56 y56Var = new y56(ta2Var, (f6c) this.b, view, false, false, true);
        y56Var.h0 = true;
        e eVar = ta2Var.d.n1;
        ta2Var.getContext();
        ta2Var.W = xy9.b(y56Var, eVar, jy9Var, true);
    }

    @Override // iy9
    public final void K() {
        py9 py9Var = ((ta2) this.c).O;
        if (py9Var != null) {
            py9Var.e(false, true);
            int i = py9Var.f0;
            py9Var.g(i != 2 ? i : 0, true);
        }
    }

    @Override // hra
    public final void L(aqa aqaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((rf1) aqaVar).a() + " " + str);
    }

    public void M(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        e29 T = e29.T(absSeekBar.getContext(), attributeSet, e, i);
        Drawable H = T.H(0);
        if (H != null) {
            if (H instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) H;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable c0 = c0(animationDrawable.getFrame(i2), true);
                    c0.setLevel(10000);
                    animationDrawable2.addFrame(c0, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                H = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(H);
        }
        Drawable H2 = T.H(1);
        if (H2 != null) {
            absSeekBar.setProgressDrawable(c0(H2, false));
        }
        T.X();
    }

    public final void N(i9 i9Var) {
        zpa zpaVar = (zpa) this.b;
        ((ActionMode.Callback) zpaVar.b).onDestroyActionMode(zpaVar.v(i9Var));
        cq cqVar = (cq) this.c;
        if (cqVar.I != null) {
            cqVar.f.getDecorView().removeCallbacks(cqVar.J);
        }
        if (cqVar.H != null) {
            t3d t3dVar = cqVar.K;
            if (t3dVar != null) {
                t3dVar.b();
            }
            t3d a = c2d.a(cqVar.H);
            a.a(0.0f);
            cqVar.K = a;
            a.d(new sp(this, (byte) 2));
        }
        cqVar.y = null;
        ViewGroup viewGroup = cqVar.N;
        WeakHashMap weakHashMap = c2d.a;
        s1d.c(viewGroup);
        cqVar.w();
    }

    @Override // hra
    public final void P(aqa aqaVar, String str) {
        rf1 rf1Var = (rf1) aqaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + rf1Var.a() + " " + str);
        e0(rf1Var);
    }

    @Override // iy9
    public final y56 Q(View view) {
        ta2 ta2Var = (ta2) this.c;
        y56 y56Var = new y56(ta2Var, (f6c) this.b, view, false, false, true);
        ta2Var.W = y56Var;
        return y56Var;
    }

    @Override // iy9
    public final void R() {
        ta2 ta2Var = (ta2) this.c;
        ta2Var.u0();
        ta2Var.v0();
    }

    @Override // iy9
    public final void S(hy9 hy9Var, View view) {
        ta2 ta2Var = (ta2) this.c;
        y56 y56Var = new y56(ta2Var, (f6c) this.b, view, false, false, true);
        y56Var.h0 = true;
        ta2Var.W = xy9.c(y56Var, ta2Var.d.n1, ta2Var.getContext(), (f6c) this.b, hy9Var, true);
    }

    public final void U(long j, File file) {
        synchronized (((l40) this.c).c) {
            ((l40) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final void V(long j, File file) {
        synchronized (((l40) this.c).c) {
            ((l40) this.c).d.put(Long.valueOf(j), file);
        }
        ((l40) this.c).a.post(new k40(this, j, (a07) this.b, file, (byte) 1));
    }

    public final boolean W(i9 i9Var, de7 de7Var) {
        ViewGroup viewGroup = ((cq) this.c).N;
        WeakHashMap weakHashMap = c2d.a;
        s1d.c(viewGroup);
        zpa zpaVar = (zpa) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) zpaVar.b;
        vxb v = zpaVar.v(i9Var);
        j3b j3bVar = (j3b) zpaVar.e;
        Menu menu = (Menu) j3bVar.get(de7Var);
        if (menu == null) {
            menu = new bf7((Context) zpaVar.c, de7Var);
            j3bVar.put(de7Var, menu);
        }
        return callback.onPrepareActionMode(v, menu);
    }

    public final void X(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        uz5 q = uz5.q(hashSet);
        hashSet.clear();
        xu4 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            ef3 ef3Var = (ef3) listIterator.next();
            ef3Var.getClass();
            ef3Var.l(z ? 1 : 3, exc);
        }
    }

    public final void Y(tv4 tv4Var) {
        uk0 uk0Var = (uk0) this.c;
        pf9 pf9Var = (pf9) this.b;
        int i = tv4Var.b;
        if (i == 0) {
            uk0Var.execute(new vbe((Object) pf9Var, (Object) tv4Var.a, (byte) 3));
        } else {
            uk0Var.execute(new rw(pf9Var, i));
        }
    }

    public final void Z(ef3 ef3Var) {
        ((HashSet) this.b).add(ef3Var);
        if (((ef3) this.c) != null) {
            return;
        }
        this.c = ef3Var;
        bc4 c = ef3Var.b.c();
        ef3Var.z = c;
        cf3 cf3Var = ef3Var.s;
        String str = ovc.a;
        c.getClass();
        cf3Var.getClass();
        cf3Var.obtainMessage(1, new df3(im6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
    }

    public final void a0() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023 A[RETURN] */
    @Override // iy9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(float f2) {
        boolean z;
        py9 py9Var = ((ta2) this.c).O;
        if (py9Var != null) {
            FrameLayout frameLayout = py9Var.L;
            if (frameLayout != null) {
                frameLayout.getLocationOnScreen(new int[2]);
                if (f2 >= r3[1]) {
                    z = true;
                    py9Var.e(z, true);
                    if (!z) {
                        return true;
                    }
                }
            }
            z = false;
            py9Var.e(z, true);
            if (!z) {
            }
        }
        return false;
    }

    public final void b0(dl2 dl2Var) {
        al2 al2Var;
        dl2 dl2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        p97 p97Var = (p97) this.b;
        dl2 dl2Var3 = (dl2) p97Var.c;
        if (hp.w()) {
            if (dl2Var3 != null) {
                ArrayList arrayList = dl2Var3.a;
                if (dl2Var != null && arrayList.size() == dl2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        cl2 b = dl2Var3.b(i);
                        cl2 b2 = dl2Var.b(i);
                        if (b == null) {
                            if (b2 == null) {
                            }
                        } else if (b2 != null && Objects.equals(b.a, b2.a) && Objects.equals(b.b, b2.b) && Objects.equals(b.c, b2.c) && b.d.equals(b2.d) && b.e == b2.e && b.f == b2.f) {
                        }
                    }
                    return;
                }
            } else if (dl2Var == null) {
                return;
            }
        }
        if (((xk2) p97Var.d) != null && dl2Var != null) {
            p97Var.j(dl2Var);
        }
        if (((xk2) p97Var.d) != null && (dl2Var2 = (dl2) p97Var.c) != null) {
            p97Var.l0(dl2Var2);
        }
        if (dl2Var != null && dl2Var.a.size() > 0 && !dl2Var.b(0).a.startsWith("audio/") && (al2Var = (al2) p97Var.b) != null) {
            al2Var.k(null, null);
        }
        xk2 xk2Var = (xk2) p97Var.d;
        if (xk2Var != null && dl2Var != null) {
            xk2Var.d = dl2Var;
            xk2Var.g = 0;
            xk2Var.h = 0;
            xk2Var.p();
        }
        p97Var.c = dl2Var;
    }

    @Override // hra
    public final void c(aqa aqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((rf1) aqaVar).a() + " " + i);
        ((p97) this.b).r0(null);
    }

    public final Drawable c0(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.c) == null) {
                this.c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = c0(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    @Override // gb3
    public final ib3 createDataSource() {
        return new bf3((Context) this.b, ((pp4) this.c).createDataSource());
    }

    @Override // iy9
    public final void d(g2a g2aVar, String str) {
        ta2 ta2Var = (ta2) this.c;
        igc igcVar = ta2Var.P;
        if (igcVar == null) {
            f6c f6cVar = (f6c) this.b;
            igcVar = new igc(new oa2((Object) this, (Object) f6cVar, (byte) 0), f6cVar);
            ta2Var.P = igcVar;
        }
        igcVar.e(g2aVar, str);
    }

    public final rkc d0(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 >= iArr.length) {
                v0e.d("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new eu3();
            }
            if (i == iArr[i2]) {
                return ((m9a[]) this.c)[i2];
            }
            i2++;
        }
    }

    @Override // tf2
    public final void dismiss() {
        ((y56) this.b).v();
    }

    @Override // sm9
    public final void e() {
        switch (this.a) {
            case 26:
                Point point = cm.q;
                if (point.x > point.y) {
                    ((bp3) this.c).finishPreviewFragment();
                    break;
                }
                break;
        }
    }

    public final void e0(rf1 rf1Var) {
        p97 p97Var = (p97) this.b;
        if (rf1Var != null) {
            mif.e("Must be called from the main thread.");
            tp9 tp9Var = rf1Var.j;
            String a = rf1Var.a();
            if (TextUtils.isEmpty(a) || tp9Var == null) {
                return;
            }
            xk2 xk2Var = (xk2) p97Var.d;
            if (xk2Var == null || !TextUtils.equals(xk2Var.c.a(), a)) {
                p97Var.r0(new xk2(rf1Var, (gra) this.c, tp9Var));
                mif.e("Must be called from the main thread.");
                CastDevice castDevice = rf1Var.k;
                String str = castDevice != null ? castDevice.d : null;
                PhotoViewer q0 = PhotoViewer.q0();
                al2.h();
                if (q0.I == null || q0.i0 == null || !q0.V0()) {
                    return;
                }
                new d51(q0.i0, new y93()).Q(org.telegram.messenger.beta.R.raw.forward, 36, !TextUtils.isEmpty(str) ? on6.a0(null, null, 2131752061, str) : on6.M0(2131752062, null)).j();
            }
        }
    }

    @Override // sm9
    public final boolean f(float f2, float f3, int i, View view) {
        byte b = 0;
        switch (this.a) {
            case 26:
                bp3 bp3Var = (bp3) this.c;
                if (view instanceof yk3) {
                    yk3 yk3Var = (yk3) view;
                    if (yk3Var.q2) {
                        bp3Var.q5(yk3Var.getDialogId(), view);
                        return true;
                    }
                }
                po3 po3Var = bp3Var.D0;
                if (po3Var != null && po3Var.getVisibility() == 0 && bp3Var.D0.n) {
                    return false;
                }
                return bp3Var.L4(view, i, f2, ((ap3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                h04 h04Var = (h04) this.c;
                if (h04Var.getParentActivity() != null && (view instanceof fo5)) {
                    ((ImageView) view.getTag(org.telegram.messenger.beta.R.id.object_tag)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(h04Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{on6.M0(2131751557, null)}, new c04(this, i, b));
                        h04Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    public final int f0(int i) {
        synchronized (h) {
            int i2 = ((SparseIntArray) this.b).get(i, -1);
            if (i2 != -1) {
                return i2;
            }
            int i3 = n;
            n = i3 + 1;
            ((SparseIntArray) this.b).append(i, i3);
            ((SparseIntArray) this.c).append(i3, i);
            return i3;
        }
    }

    public final void h() {
        String str = (String) this.b;
        try {
            new File((File) ((wk4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override // hra
    public final void i(aqa aqaVar) {
        rf1 rf1Var = (rf1) aqaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + rf1Var.a());
        e0(rf1Var);
    }

    @Override // sm9
    public final void j(float f2) {
        switch (this.a) {
            case 26:
                Point point = cm.q;
                if (point.x > point.y) {
                    ((bp3) this.c).movePreviewFragment(f2);
                    break;
                }
                break;
        }
    }

    @Override // hra
    public final void k(aqa aqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((rf1) aqaVar).a() + " " + i);
    }

    @Override // iy9
    public final void m(int i) {
        ((ta2) this.c).k0(74, i);
    }

    @Override // iy9
    public final void n() {
        ta2 ta2Var = (ta2) this.c;
        ky9 ky9Var = ta2Var.N;
        py9 py9Var = ta2Var.O;
        if (py9Var != null) {
            xx9 xx9Var = ky9Var.z3;
            int i = (xx9Var != null && xx9Var.w() && ky9Var.L4()) ? 1 : 0;
            if (py9Var.e0 == 2) {
                py9Var.f0 = i;
            } else {
                py9Var.g(i, true);
            }
            if (i != 0) {
                ta2Var.t0();
            }
        }
        ta2Var.w0();
    }

    public final void o(ud3 ud3Var) {
        synchronized (ud3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new d50(this, ud3Var, (byte) 0));
        }
    }

    @Override // iy9
    public final void onContentChanged() {
        ta2 ta2Var = (ta2) this.c;
        py9 py9Var = ta2Var.O;
        if (py9Var != null) {
            py9Var.setSendLoading(ta2Var.N.p3());
        }
        ta2Var.r0(true);
        ta2Var.v0();
        ja2 ja2Var = ta2Var.p0;
        cm.r(ja2Var);
        cm.g3(ja2Var, 1000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public final ArrayList p() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        uu6 uu6Var = (uu6) this.c;
        Context context = (Context) this.b;
        Class cls = (Class) uu6Var.a;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) cls), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", cls + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new iu2((String) it.next(), (byte) 0));
        }
        return arrayList2;
    }

    @Override // tf2
    public final void q() {
        ((y56) this.b).v();
        zw1 zw1Var = (zw1) this.c;
        zw1Var.Nc(true);
        d51.A(zw1Var, zw1Var.getMessagesController().p2(zw1Var.o6, zw1Var.c(), null), zw1Var.Ka).j();
    }

    @Override // iy9
    public final void r() {
        py9 py9Var = ((ta2) this.c).O;
        if (py9Var != null) {
            int i = py9Var.e0;
            if (i == 2) {
                i = 0;
            }
            py9Var.f0 = i;
            py9Var.e(false, false);
            py9Var.g(2, true);
        }
    }

    @Override // tf2
    public final void s() {
        ((y56) this.b).v();
        zw1 zw1Var = (zw1) this.c;
        if (zw1Var.o6 == 0 || zw1Var.j4 == 3) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", zw1Var.o6);
        if (zw1Var.c() != 0) {
            bundle.putLong("topic_id", zw1Var.c());
        }
        zw1Var.presentFragment(new za9(bundle, zw1Var.Ka));
    }

    @Override // hra
    public final void t(aqa aqaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((rf1) aqaVar).a());
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    ml0 ml0Var = (ml0) this.c;
                    if (ml0Var == null) {
                        ml0Var = ((p97) this.b).I();
                        this.c = ml0Var;
                    }
                    return ml0Var.toString();
                } catch (d18 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final ev7 u(int i, long j, boolean z) {
        y2a y2aVar = (y2a) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray U = y2aVar.U(j, 0L);
        ev7 ev7Var = (ev7) (U != null ? U.get(j2) : null);
        if (ev7Var != null || !z) {
            return ev7Var;
        }
        ev7 ev7Var2 = new ev7();
        y2aVar.c0(j, 0L, j2, ev7Var2);
        return ev7Var2;
    }

    public final pe4 v(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((ie3) this.b).a();
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                }
            }
            a = null;
        }
        if (a == null) {
            return null;
        }
        try {
            return (pe4) a.newInstance(objArr);
        } catch (Exception e3) {
            au3.f("Unexpected error creating extractor", e3);
            return null;
        }
    }

    @Override // tf2
    public final void w() {
        int i;
        ((y56) this.b).v();
        zw1 zw1Var = (zw1) this.c;
        i = ((e) zw1Var).currentAccount;
        SharedPreferences sharedPreferences = ep7.s1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + t38.p(zw1Var.o6, zw1Var.c(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + t38.p(zw1Var.o6, zw1Var.c(), false), z2).apply();
        if (d51.a(zw1Var)) {
            d51.S(z ? 1 : 0, zw1Var.getResourceProvider(), zw1Var).j();
        }
        zw1Var.Gd(false);
    }

    @Override // iy9
    public final void x(yv9 yv9Var, boolean z) {
        ((ta2) this.c).d.A0(yv9Var, z);
    }

    @Override // iy9
    public final void y() {
        ta2 ta2Var = (ta2) this.c;
        if (ta2Var.getCurrentItemTop() != ta2Var.a0) {
            ta2Var.d.q1(ta2Var, 0);
        }
        ta2Var.x0();
        ta2Var.s0();
    }

    @Override // hra
    public final void z(aqa aqaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((rf1) aqaVar).a() + " " + z);
    }

    private final void O() {
    }

    @Override // tf2
    public final void a() {
    }

    private final void T(float f2) {
    }

    public /* synthetic */ yk2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ yk2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ yk2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yk2(wk4 wk4Var) {
        this.a = (byte) 2;
        this.b = wk4Var;
        this.c = f;
    }

    public yk2(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 25:
                this.b = context;
                this.c = null;
                break;
            default:
                pp4 pp4Var = new pp4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = pp4Var;
                break;
        }
    }

    public yk2(zpa zpaVar, e4g e4gVar, vf3 vf3Var) {
        this.a = (byte) 29;
        this.b = zpaVar;
        this.c = vf3Var;
    }

    public yk2(Handler handler, h50 h50Var) {
        this.a = (byte) 7;
        if (h50Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = h50Var;
    }

    public yk2(EditText editText) {
        this.a = (byte) 28;
        this.b = editText;
        x44 x44Var = new x44(editText);
        this.c = x44Var;
        editText.addTextChangedListener(x44Var);
        if (g34.b == null) {
            synchronized (g34.a) {
                if (g34.b == null) {
                    g34 g34Var = new g34();
                    try {
                        g34.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, g34.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    g34.b = g34Var;
                }
            }
        }
        editText.setEditableFactory(g34.b);
    }

    public yk2(zi3 zi3Var) {
        this.a = (byte) 24;
        this.c = zi3Var;
    }

    public yk2(ie3 ie3Var) {
        this.a = (byte) 23;
        this.b = ie3Var;
        this.c = new AtomicBoolean(false);
    }

    public yk2(h04 h04Var) {
        this.a = (byte) 27;
        this.c = h04Var;
        this.b = new Rect();
    }
}
