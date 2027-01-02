// default package

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.cast.CastDevice;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class yg2 implements h9a, e95, i95, ll0, yf7, cc2, i14, z02, r66, ResultCallback, ila, n63 {
    public static volatile yg2 d;
    public static final int[] e = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final qii f = new qii(22);
    public static final Object h = new Object();
    public static int n;
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public yg2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                break;
            case 7:
                this.b = ByteBuffer.allocateDirect(500);
                break;
            case 27:
                this.b = new HashSet();
                break;
            default:
                ee1 c = ee1.c(a.b);
                nw1 nw1Var = new nw1((byte) 15);
                c.getClass();
                c7i.e("Must be called from the main thread.");
                g9a g9aVar = c.c;
                g9aVar.getClass();
                byte b2 = 2;
                boolean z = false;
                try {
                    aog aogVar = g9aVar.a;
                    gjg gjgVar = new gjg(nw1Var);
                    Parcel R = aogVar.R();
                    rtg.d(R, gjgVar);
                    aogVar.V(R, 4);
                } catch (RemoteException e2) {
                    g9a.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", aog.class.getSimpleName());
                }
                this.b = new qg2(b2, z);
                g9a b3 = c.b();
                this.c = b3;
                b3.a(this);
                h0(b3.c());
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static yg2 d(Context context) {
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
            return new yg2(fileChannel, fileLock, false, (byte) 24);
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

    public static yg2 r() {
        yg2 yg2Var;
        yg2 yg2Var2 = d;
        if (yg2Var2 != null) {
            return yg2Var2;
        }
        synchronized (yg2.class) {
            yg2Var = d;
            if (yg2Var == null) {
                yg2Var = new yg2((byte) 0);
                d = yg2Var;
            }
        }
        return yg2Var;
    }

    @Override // e95
    public final void B() {
        ((ns0) this.c).c.K1();
    }

    @Override // r66
    public final void C() {
        m92 m92Var = (m92) this.c;
        ou5 ou5Var = new ou5((Context) this.b, m92Var.p0, m92Var.c0, m92Var.s0, m92Var, m92Var.d0, true, lc2.T(m92Var.b0));
        m92Var.t0 = ou5Var;
        ou5Var.show();
    }

    @Override // cc2
    public final void D() {
        int i;
        ((uv5) this.b).v();
        ku1 ku1Var = (ku1) this.c;
        i = ((e) ku1Var).currentAccount;
        SharedPreferences sharedPreferences = rd7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + is7.r(ku1Var.q6, ku1Var.b(), false), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + is7.r(ku1Var.q6, ku1Var.b(), false), z2).apply();
        if (d41.a(ku1Var)) {
            d41.S(z ? 1 : 0, ku1Var.getResourceProvider(), ku1Var).j();
        }
        ku1Var.Td(false);
    }

    @Override // cc2
    public final void F(int i) {
        ((uv5) this.b).v();
        ku1 ku1Var = (ku1) this.c;
        if (i != 0) {
            ku1Var.getNotificationsController().M(ku1Var.q6, i, ku1Var.b());
            if (d41.a(ku1Var)) {
                d41.z(ku1Var, 5, i, ku1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        if (ku1Var.getMessagesController().t2(ku1Var.q6, ku1Var.b(), null)) {
            ku1Var.Zc(true);
        }
        if (d41.a(ku1Var)) {
            d41.z(ku1Var, 4, i, ku1Var.getResourceProvider()).j();
        }
    }

    @Override // i14
    public final int G() {
        return 0;
    }

    public final boolean H() {
        return ((xg2) ((qg2) this.b).d) != null;
    }

    @Override // e95
    public final void I(float f2, float f3, int i, int i2) {
        ns0 ns0Var = (ns0) this.c;
        mgf mgfVar = ns0Var.d;
        mgfVar.x1(i);
        hs0 hs0Var = ns0Var.c;
        ns0Var.d(hs0Var.getWidth());
        hs0Var.e0();
        if (i2 >= 0) {
            f2 = f3;
        } else {
            i2 = 0;
        }
        mgfVar.g1(i2, Math.round(f2) - hs0Var.getPaddingTop());
    }

    @Override // z02
    public final void J(o1 o1Var) {
        jq7.f(((k72) this.c).M).d(o1Var);
    }

    @Override // h9a
    public final void J0(g8a g8aVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((ie1) g8aVar).a() + " " + z);
    }

    @Override // i14
    public final boolean J2() {
        return false;
    }

    public void K(AttributeSet attributeSet, int i) {
        switch (this.a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                lu6 J0 = lu6.J0(absSeekBar.getContext(), attributeSet, e, i);
                Drawable E0 = J0.E0(0);
                if (E0 != null) {
                    if (E0 instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) E0;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable g0 = g0(animationDrawable.getFrame(i2), true);
                            g0.setLevel(10000);
                            animationDrawable2.addFrame(g0, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        E0 = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(E0);
                }
                Drawable E02 = J0.E0(1);
                if (E02 != null) {
                    absSeekBar.setProgressDrawable(g0(E02, false));
                }
                J0.O0();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, i39.i, i, 0);
                try {
                    boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
                    obtainStyledAttributes.recycle();
                    e0(z);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    @Override // ll0
    public final f96 L(xu6 xu6Var) {
        Uri uri;
        byte[] bArr;
        yy6 yy6Var = (yy6) this.c;
        if (yy6Var != null && (((uri = (Uri) yy6Var.c) != null && uri.equals(xu6Var.n)) || ((bArr = (byte[]) yy6Var.b) != null && Arrays.equals(bArr, xu6Var.k)))) {
            f96 f96Var = (f96) ((yy6) this.c).d;
            f96Var.getClass();
            return f96Var;
        }
        f96 L = ((ll0) this.b).L(xu6Var);
        if (L == null) {
            return null;
        }
        this.c = new yy6(xu6Var, L);
        return L;
    }

    public final ey3 M(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        ya3 ya3Var = (ya3) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            nf3 nf3Var = (nf3) ya3Var.b;
            if (!(inputConnection instanceof ey3)) {
                inputConnection = new ey3((EditText) nf3Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (ey3) inputConnection2;
    }

    @Override // i95
    public final int N() {
        return pm.M(18.0f);
    }

    @Override // i14
    public final void O(View view, dsb dsbVar, String str, Object obj, j57 j57Var, boolean z, int i) {
        ((xjf) this.b).a(new xj8(dsbVar, obj));
        ((f51) this.c).V(true);
    }

    @Override // e95
    public final boolean P(float f2) {
        ns0 ns0Var = (ns0) this.c;
        hs0 hs0Var = ns0Var.c;
        bfa bfaVar = ns0Var.J;
        return (ns0Var.a == null || ns0Var.getParent() == null || bfaVar.n.getCurrentView() != ns0Var || bfaVar.L.r1 || ns0Var.y || ns0Var.n.b() <= 0 || hs0Var.getFastScroll().n || f2 < ((float) (hs0Var.getPaddingTop() - pm.M(2.0f)))) ? false : true;
    }

    @Override // i14
    public final boolean P2() {
        return false;
    }

    @Override // h9a
    public final void R0(g8a g8aVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((ie1) g8aVar).a() + " " + i);
    }

    @Override // h9a
    public final void S(g8a g8aVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((ie1) g8aVar).a() + " " + i);
    }

    public final void T(long j, byte[] bArr) {
        char c;
        long j2;
        int i = jq7.t2;
        p40 p40Var = (p40) this.c;
        if (p40Var.h) {
            p40Var.h = false;
            p40Var.b.i();
            return;
        }
        d50 d50Var = p40Var.b;
        d50Var.getClass();
        d50.s();
        a50 a50Var = d50Var.z;
        pt6 pt6Var = null;
        File file = (d50Var.G != 5 || a50Var == null) ? null : a50Var.b;
        ya3 ya3Var = (ya3) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = (MediaController) ya3Var.b;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            xc4.e("AudioRecorderV2 failed", illegalStateException);
            jq7.f(mediaController.j1).k(jq7.o2, Integer.valueOf(mediaController.i1));
            mediaController.s(false);
            return;
        }
        MediaController mediaController2 = (MediaController) ya3Var.b;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.E0(file, j, bArr);
        pt6 pt6Var2 = mediaController2.F1;
        mediaController2.F1 = null;
        jq7.f(mediaController2.j1).k(jq7.q2, new Object[0]);
        int i2 = mediaController2.j1;
        if (pt6Var2 != null) {
            jq7.f(i2).k(i, Integer.valueOf(mediaController2.i1), mediaController2.h1, file.getAbsolutePath(), Boolean.TRUE, Float.valueOf(pt6Var2.d), Float.valueOf(pt6Var2.e));
        } else {
            ut6 e0 = ut6.e0(i2);
            long j3 = mediaController2.m1;
            long j4 = mediaController2.n1;
            String absolutePath = file.getAbsolutePath();
            boolean z = mediaController2.D1;
            if (mediaController2.h1 == null) {
                c = 2;
                j2 = j3;
            } else {
                pt6Var = new pt6();
                pt6Var.a = absolutePath;
                c = 2;
                j2 = j3;
                pt6Var.b = mediaController2.l1;
                pt6Var.c = z;
                pt6Var.d = 0.0f;
                pt6Var.e = 1.0f;
            }
            e0.F1(j2, j4, pt6Var);
            jq7 f2 = jq7.f(mediaController2.j1);
            Integer valueOf = Integer.valueOf(mediaController2.i1);
            rsb rsbVar = mediaController2.h1;
            String absolutePath2 = file.getAbsolutePath();
            Object[] objArr = new Object[3];
            objArr[0] = valueOf;
            objArr[1] = rsbVar;
            objArr[c] = absolutePath2;
            f2.k(i, objArr);
        }
        if (pt6Var2 == null) {
            mediaController2.W(false);
            MediaController.h0(false);
        }
    }

    @Override // z02
    public final void T1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        ni9 ni9Var = ((k72) this.c).N;
        f12 f12Var = (f12) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f12Var.s1;
        if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            em0 em0Var = ni9Var.m4;
            ni9Var.m4 = null;
            int i4 = 0;
            while (true) {
                if (i4 >= selectedPhotosOrder.size()) {
                    break;
                }
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
                if (!(obj instanceof vp6)) {
                    i4++;
                } else if (em0Var != null) {
                    ni9Var.Y1(em0Var, (vp6) obj);
                } else {
                    ni9Var.j2((vp6) obj);
                }
            }
        }
        ni9Var.m4 = null;
        f12Var.V(true);
    }

    @Override // i95
    public final void U(Canvas canvas, View view, long j) {
        ((ns0) this.c).c.drawChild(canvas, view, j);
    }

    @Override // ll0
    public final f96 V(byte[] bArr) {
        byte[] bArr2;
        yy6 yy6Var = (yy6) this.c;
        if (yy6Var == null || (bArr2 = (byte[]) yy6Var.b) == null || !Arrays.equals(bArr2, bArr)) {
            f96 V = ((ll0) this.b).V(bArr);
            this.c = new yy6(bArr, V);
            return V;
        }
        f96 f96Var = (f96) ((yy6) this.c).d;
        f96Var.getClass();
        return f96Var;
    }

    public final void W(Exception exc, boolean z) {
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        xp5 q = xp5.q(hashSet);
        hashSet.clear();
        sn4 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            ja3 ja3Var = (ja3) listIterator.next();
            ja3Var.getClass();
            ja3Var.l(z ? 1 : 3, exc);
        }
    }

    public final void X(ja3 ja3Var) {
        ((HashSet) this.b).add(ja3Var);
        if (((ja3) this.c) != null) {
            return;
        }
        this.c = ja3Var;
        t54 f2 = ja3Var.b.f();
        ja3Var.z = f2;
        ha3 ha3Var = ja3Var.s;
        String str = ojf.a;
        f2.getClass();
        ha3Var.getClass();
        ha3Var.obtainMessage(1, new ia3(sb6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), f2)).sendToTarget();
    }

    @Override // h9a
    public final void X1(g8a g8aVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((ie1) g8aVar).a() + " " + str);
    }

    @Override // e95
    public final void Y() {
        ns0 ns0Var = (ns0) this.c;
        ns0Var.b();
        ns0Var.c.invalidate();
    }

    public final void Z() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    @Override // i14
    public final long a() {
        return 0L;
    }

    @Override // i14
    public final boolean a0() {
        return false;
    }

    @Override // i14, f2b
    public final boolean b() {
        return false;
    }

    @Override // e95
    public final void b0() {
        ((ns0) this.c).c.P0(true);
    }

    @Override // e95, i95
    public final int c(View view) {
        if (!(view instanceof bha) || !(view.getLayoutParams() instanceof l89)) {
            return TLObject.FLAG_31;
        }
        ((ns0) this.c).c.getClass();
        int U = RecyclerView.U(view);
        return U != -1 ? U : TLObject.FLAG_31;
    }

    @Override // e95
    public final int c0(Object obj) {
        a3b a3bVar;
        is0 is0Var = ((ns0) this.c).n;
        int indexOf = is0Var.d.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if (!(obj instanceof n57) || (a3bVar = is0Var.e) == null) {
            return TLObject.FLAG_31;
        }
        n57 n57Var = (n57) obj;
        ArrayList arrayList = a3bVar.i;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            n57 n57Var2 = (n57) arrayList.get(i);
            if (n57Var2 == n57Var || n57Var2.j1() == n57Var.j1()) {
                return is0Var.d.size() + i;
            }
        }
        return TLObject.FLAG_31;
    }

    @Override // n63
    public final p63 createDataSource() {
        return new ga3((Context) this.b, ((mi4) this.c).createDataSource());
    }

    public final void d0(dh2 dh2Var) {
        ah2 ah2Var;
        dh2 dh2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        qg2 qg2Var = (qg2) this.b;
        dh2 dh2Var3 = (dh2) qg2Var.c;
        if (up.x()) {
            if (dh2Var3 != null) {
                ArrayList arrayList = dh2Var3.a;
                if (dh2Var != null && arrayList.size() == dh2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ch2 i2 = dh2Var3.i(i);
                        ch2 i3 = dh2Var.i(i);
                        if (i2 == null) {
                            if (i3 == null) {
                            }
                        } else if (i3 != null && Objects.equals(i2.a, i3.a) && Objects.equals(i2.b, i3.b) && Objects.equals(i2.c, i3.c) && i2.d.equals(i3.d) && i2.e == i3.e && i2.f == i3.f) {
                        }
                    }
                    return;
                }
            } else if (dh2Var == null) {
                return;
            }
        }
        if (((xg2) qg2Var.d) != null && dh2Var != null) {
            qg2Var.h(dh2Var);
        }
        if (((xg2) qg2Var.d) != null && (dh2Var2 = (dh2) qg2Var.c) != null) {
            qg2Var.J(dh2Var2);
        }
        if (dh2Var != null && dh2Var.a.size() > 0 && !dh2Var.i(0).a.startsWith("audio/") && (ah2Var = (ah2) qg2Var.b) != null) {
            ah2Var.k(null, null);
        }
        xg2 xg2Var = (xg2) qg2Var.d;
        if (xg2Var != null && dh2Var != null) {
            xg2Var.d = dh2Var;
            xg2Var.g = 0;
            xg2Var.h = 0;
            xg2Var.p();
        }
        qg2Var.c = dh2Var;
    }

    @Override // cc2
    public final void dismiss() {
        ((uv5) this.b).v();
    }

    public final wj0 e() {
        if (((wq8) this.b) != null) {
            return new wj0(this);
        }
        tag.j("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    public final void e0(boolean z) {
        lz3 lz3Var = (lz3) ((nf3) ((ya3) this.c).b).c;
        if (lz3Var.c != z) {
            if (lz3Var.b != null) {
                zx3 a = zx3.a();
                kz3 kz3Var = lz3Var.b;
                a.getClass();
                h7i.a(kz3Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(kz3Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            lz3Var.c = z;
            if (z) {
                lz3.a(lz3Var.a, zx3.a().b());
            }
        }
    }

    @Override // i14, f2b
    public final boolean f() {
        return false;
    }

    public final void f0(wq8 wq8Var) {
        this.b = wq8Var;
        if (wq8Var.a() != null) {
            wq8Var.a().getClass();
            String str = wq8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    @Override // e95
    public final boolean g() {
        return !((ns0) this.c).J.L.a;
    }

    public final Drawable g0(Drawable drawable, boolean z) {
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
            drawableArr[i] = g0(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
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

    public final boolean h(int i) {
        return ((xk4) this.b).a.get(i);
    }

    public final void h0(ie1 ie1Var) {
        qg2 qg2Var = (qg2) this.b;
        if (ie1Var != null) {
            c7i.e("Must be called from the main thread.");
            pa9 pa9Var = ie1Var.j;
            String a = ie1Var.a();
            if (TextUtils.isEmpty(a) || pa9Var == null) {
                return;
            }
            xg2 xg2Var = (xg2) qg2Var.d;
            if (xg2Var == null || !TextUtils.equals(xg2Var.c.a(), a)) {
                qg2Var.M(new xg2(ie1Var, (g9a) this.c, pa9Var));
                c7i.e("Must be called from the main thread.");
                CastDevice castDevice = ie1Var.k;
                String str = castDevice != null ? castDevice.d : null;
                PhotoViewer s0 = PhotoViewer.s0();
                ah2.h();
                if (s0.I == null || s0.i0 == null || !s0.W0()) {
                    return;
                }
                new d41(s0.i0, new e53()).Q(org.telegram.messenger.beta.R.raw.forward, 36, !TextUtils.isEmpty(str) ? md6.a0(null, null, 2131752025, str) : md6.M0(2131752026, null)).j();
            }
        }
    }

    @Override // h9a
    public final void h2(g8a g8aVar, String str) {
        ie1 ie1Var = (ie1) g8aVar;
        Log.d("CAST_SESSION", "onSessionStarted " + ie1Var.a() + " " + str);
        h0(ie1Var);
    }

    @Override // h9a
    public final void i(g8a g8aVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((ie1) g8aVar).a() + " " + i);
        ((qg2) this.b).M(null);
    }

    @Override // e95
    public final void i0(h95 h95Var) {
        b12 b12Var = (b12) this.b;
        ns0 ns0Var = (ns0) this.c;
        int b = ns0Var.n.b();
        hs0 hs0Var = ns0Var.c;
        int paddingBottom = hs0Var.getPaddingBottom();
        h95Var.j = false;
        h95Var.k = false;
        h95Var.l = b;
        h95Var.m = 0;
        h95Var.n = paddingBottom;
        int width = hs0Var.getWidth();
        for (int i : (int[]) h95Var.c.clone()) {
            b12Var.e(width, pm.M(2.0f), i, pm.M(2.0f));
            int i2 = b12Var.c;
            int i3 = b12Var.b;
            int i4 = b12Var.d;
            int i5 = b12Var.a;
            h95Var.p(i, i2, (int) (i2 * 1.25f), i3, i4, op1.i(i5, 1, i3, i2 * i5), 0);
        }
    }

    public final void j() {
        String str = (String) this.b;
        try {
            new File((File) ((ee4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    public final void j0(ArrayList arrayList) {
        bu7 bu7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((au7) arrayList.get(i)).a == 1) {
                try {
                    bu7Var = new bu7((au7) arrayList.get(i));
                } catch (zt7 unused) {
                    bu7Var = null;
                }
                this.c = bu7Var;
            }
        }
    }

    @Override // ila
    public final void k(int i) {
        ki2 ki2Var = (ki2) this.c;
        ki2Var.s1 = i;
        ki2Var.A0(true);
    }

    public final int k0(int i) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public final ArrayList l() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        pk6 pk6Var = (pk6) this.c;
        Context context = (Context) this.b;
        Class cls = (Class) pk6Var.b;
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
            arrayList2.add(new dq2((String) it.next(), (byte) 0));
        }
        return arrayList2;
    }

    @Override // i14
    public final void l1(long j, dsb dsbVar, String str, boolean z) {
        ((xjf) this.b).a(new xj8(dsbVar, null));
        ((f51) this.c).V(true);
    }

    @Override // i95
    public final int m() {
        return 0;
    }

    public final e84 n(Object... objArr) {
        Constructor b;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        b = ((o93) this.b).b();
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                }
            }
            b = null;
        }
        if (b == null) {
            return null;
        }
        try {
            return (e84) b.newInstance(objArr);
        } catch (Exception e3) {
            cp3.e("Unexpected error creating extractor", e3);
            return null;
        }
    }

    @Override // e95
    public final float n0() {
        return ((ns0) this.c).c.getPaddingTop();
    }

    @Override // yf7
    public final void o(boolean z) {
        h91 h91Var = (h91) ((l31) this.c).c;
        h91Var.y.finishFragment();
        ku1 ku1Var = (ku1) this.b;
        k91 k91Var = h91Var.y;
        ku1Var.q6(k91Var.T, k91Var.U + 86400, z);
    }

    @Override // h9a
    public final void o1(g8a g8aVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((ie1) g8aVar).a() + " " + i);
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        be2 be2Var = (be2) this.c;
        le2 le2Var = (le2) this.b;
        jq7.f(be2Var.a).d(new x92(this, le2Var.d((le2Var.f.c ? 2 : 0) | 5), (byte) 10));
        be2Var.T1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(bvb bvbVar) {
        Toast.makeText(((be2) this.c).getContext(), bvbVar.text, 0).show();
    }

    @Override // h9a
    public final void r0(g8a g8aVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((ie1) g8aVar).a());
    }

    @Override // r66
    public final void s() {
        ((m92) this.c).j0(true);
    }

    @Override // i14
    public final boolean s0() {
        return false;
    }

    @Override // z02
    public final boolean s2() {
        return false;
    }

    @Override // e95
    public final Object t(int i) {
        is0 is0Var = ((ns0) this.c).n;
        if (i < 0) {
            return null;
        }
        if (i < is0Var.d.size()) {
            return is0Var.d.get(i);
        }
        int size = i - is0Var.d.size();
        a3b a3bVar = is0Var.e;
        if (a3bVar == null || size >= a3bVar.i.size()) {
            return null;
        }
        return is0Var.e.i.get(size);
    }

    @Override // e95
    public final int t0() {
        return ((ns0) this.c).d.J;
    }

    @Override // ila
    public final void u() {
        ii2 ii2Var = (ii2) this.b;
        ii2Var.z(0 - ii2Var.getScrollX(), ((ki2) this.c).m1.getMeasuredHeight() - ii2Var.getScrollY(), false);
    }

    @Override // e95
    public final void u0(int i, boolean z) {
        ns0 ns0Var = (ns0) this.c;
        hs0 hs0Var = ns0Var.c;
        if (z) {
            bfa bfaVar = ns0Var.J;
            ns0Var.b = i;
            bfaVar.H = i;
            yda.G(i);
        }
        hs0Var.K1();
        pm.a4(hs0Var);
        ns0Var.b();
        hs0Var.invalidate();
    }

    public final KeyListener v(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        if (keyListener instanceof hy3) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new hy3(keyListener);
    }

    @Override // h9a
    public final void x(g8a g8aVar) {
        ie1 ie1Var = (ie1) g8aVar;
        Log.d("CAST_SESSION", "onSessionStarting " + ie1Var.a());
        h0(ie1Var);
    }

    @Override // z02
    public final boolean x0() {
        return false;
    }

    @Override // i14
    public final float x1() {
        return 0.0f;
    }

    @Override // cc2
    public final void y() {
        ((uv5) this.b).v();
        ku1 ku1Var = (ku1) this.c;
        ku1Var.Zc(true);
        d41.A(ku1Var, ku1Var.getMessagesController().t2(ku1Var.q6, ku1Var.b(), null), ku1Var.Na).j();
    }

    @Override // cc2
    public final void z() {
        ((uv5) this.b).v();
        ku1 ku1Var = (ku1) this.c;
        if (ku1Var.q6 == 0 || ku1Var.k4 == 3) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ku1Var.q6);
        if (ku1Var.b() != 0) {
            bundle.putLong("topic_id", ku1Var.b());
        }
        ku1Var.presentFragment(new uw8(bundle, ku1Var.Na));
    }

    @Override // i14
    public final boolean z0() {
        return false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    @Override // e95
    public final void A() {
    }

    @Override // i14
    public final void B1() {
    }

    @Override // z02
    public final void O0() {
    }

    @Override // r66
    public final void Q() {
    }

    @Override // i14
    public final void Y1() {
    }

    @Override // z02
    public final void d1() {
    }

    @Override // i14
    public final void i1() {
    }

    @Override // i14
    public final void o2() {
    }

    @Override // r66
    public final void p() {
    }

    @Override // cc2
    public final void w() {
    }

    @Override // i14
    public final void D0(String str) {
    }

    @Override // i14
    public final void H1(int i) {
    }

    @Override // i14
    public final void H2(long j) {
    }

    @Override // i14
    public final void M2(vzc vzcVar) {
    }

    @Override // i14
    public final void R(ddf ddfVar) {
    }

    @Override // i14
    public final void W1(ArrayList arrayList) {
    }

    @Override // i14
    public final void e1(vzc vzcVar) {
    }

    @Override // z02
    public final void k1(Object obj) {
    }

    @Override // i14
    public final void m0(int i) {
    }

    @Override // z02
    public final void q0(w8d w8dVar) {
    }

    @Override // i14
    public final void E(Object obj, Object obj2) {
    }

    @Override // i14
    public final void G2(uzc uzcVar, a5c a5cVar, boolean z) {
    }

    public /* synthetic */ yg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ yg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ yg2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ yg2(byte b, boolean z) {
        this.a = b;
    }

    public yg2(ee4 ee4Var) {
        this.a = (byte) 2;
        this.b = ee4Var;
        this.c = f;
    }

    public yg2(EditText editText) {
        this.a = (byte) 5;
        this.b = editText;
        this.c = new ya3(editText);
    }

    public yg2(Context context) {
        this.a = (byte) 26;
        mi4 mi4Var = new mi4((byte) 7);
        this.b = context.getApplicationContext();
        this.c = mi4Var;
    }

    public yg2(xk4 xk4Var, SparseArray sparseArray) {
        this.a = (byte) 4;
        this.b = xk4Var;
        SparseBooleanArray sparseBooleanArray = xk4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = xk4Var.a(i);
            cl clVar = (cl) sparseArray.get(a);
            clVar.getClass();
            sparseArray2.append(a, clVar);
        }
        this.c = sparseArray2;
    }

    public yg2(ge3 ge3Var) {
        this.a = (byte) 29;
        this.c = ge3Var;
    }

    public yg2(o93 o93Var) {
        this.a = (byte) 28;
        this.b = o93Var;
        this.c = new AtomicBoolean(false);
    }

    public yg2(ns0 ns0Var) {
        this.a = (byte) 10;
        this.c = ns0Var;
        this.b = new b12();
    }

    @Override // z02
    public final void n1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // i95
    public final void q(Canvas canvas, float f2, float f3, float f4, float f5, boolean z) {
    }

    @Override // i14
    public final void k2(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }
}
