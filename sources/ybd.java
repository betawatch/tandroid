// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ybd extends ibd {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ybd(ea6 ea6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = ea6Var;
    }

    @Override // dcd
    public final void a(Status status) {
        this.b.trySetException(new ao(status));
    }

    @Override // dcd
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // dcd
    public final /* bridge */ /* synthetic */ void c(ylc ylcVar, boolean z) {
        byte b = this.c;
    }

    @Override // dcd
    public final void d(abd abdVar) {
        try {
            k(abdVar);
        } catch (DeadObjectException e) {
            a(dcd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(dcd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // ibd
    public final l94[] f(abd abdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((mbd) obj).a.b;
            default:
                mbd mbdVar = (mbd) abdVar.f.get((ea6) obj);
                if (mbdVar == null) {
                    return null;
                }
                return mbdVar.a.b;
        }
    }

    @Override // ibd
    public final boolean g(abd abdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((mbd) obj).a.c;
            default:
                mbd mbdVar = (mbd) abdVar.f.get((ea6) obj);
                return mbdVar != null && mbdVar.a.c;
        }
    }

    @Override // ibd
    public final int h(abd abdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((mbd) obj).a.d;
            default:
                mbd mbdVar = (mbd) abdVar.f.get((ea6) obj);
                if (mbdVar != null) {
                    return mbdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(abd abdVar) {
        switch (this.c) {
            case 0:
                mbd mbdVar = (mbd) this.d;
                nbd nbdVar = mbdVar.a;
                nbdVar.e.a.accept(abdVar.b, this.b);
                ea6 ea6Var = nbdVar.a.b;
                if (ea6Var != null) {
                    abdVar.f.put(ea6Var, mbdVar);
                    break;
                }
                break;
            default:
                mbd mbdVar2 = (mbd) abdVar.f.remove((ea6) this.d);
                if (mbdVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((vc9) mbdVar2.b.c).b.accept(abdVar.b, this.b);
                    mbdVar2.a.a.b = null;
                    break;
                }
        }
    }

    public ybd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ybd(mbd mbdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = mbdVar;
    }

    private final /* bridge */ /* synthetic */ void i(ylc ylcVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(ylc ylcVar, boolean z) {
    }
}
