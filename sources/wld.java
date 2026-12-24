// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class wld extends gld {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wld(df6 df6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = df6Var;
    }

    @Override // bmd
    public final void a(Status status) {
        this.b.trySetException(new bp(status));
    }

    @Override // bmd
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // bmd
    public final /* bridge */ /* synthetic */ void c(zob zobVar, boolean z) {
        byte b = this.c;
    }

    @Override // bmd
    public final void d(ykd ykdVar) {
        try {
            k(ykdVar);
        } catch (DeadObjectException e) {
            a(bmd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(bmd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // gld
    public final vb4[] f(ykd ykdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((kld) obj).a.b;
            default:
                kld kldVar = (kld) ykdVar.f.get((df6) obj);
                if (kldVar == null) {
                    return null;
                }
                return kldVar.a.b;
        }
    }

    @Override // gld
    public final boolean g(ykd ykdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((kld) obj).a.c;
            default:
                kld kldVar = (kld) ykdVar.f.get((df6) obj);
                return kldVar != null && kldVar.a.c;
        }
    }

    @Override // gld
    public final int h(ykd ykdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((kld) obj).a.d;
            default:
                kld kldVar = (kld) ykdVar.f.get((df6) obj);
                if (kldVar != null) {
                    return kldVar.a.d;
                }
                return -1;
        }
    }

    public final void k(ykd ykdVar) {
        switch (this.c) {
            case 0:
                kld kldVar = (kld) this.d;
                lld lldVar = kldVar.a;
                lldVar.e.a.accept(ykdVar.b, this.b);
                df6 df6Var = lldVar.a.b;
                if (df6Var != null) {
                    ykdVar.f.put(df6Var, kldVar);
                    break;
                }
                break;
            default:
                kld kldVar2 = (kld) ykdVar.f.remove((df6) this.d);
                if (kldVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((dk9) kldVar2.b.c).b.accept(ykdVar.b, this.b);
                    kldVar2.a.a.b = null;
                    break;
                }
        }
    }

    public wld(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wld(kld kldVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = kldVar;
    }

    private final /* bridge */ /* synthetic */ void i(zob zobVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(zob zobVar, boolean z) {
    }
}
