// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vfd extends ffd {
    public final TaskCompletionSource b;
    public final /* synthetic */ byte c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public vfd(mc6 mc6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = mc6Var;
    }

    @Override // agd
    public final void a(Status status) {
        this.b.trySetException(new to(status));
    }

    @Override // agd
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override // agd
    public final /* bridge */ /* synthetic */ void c(bec becVar, boolean z) {
        byte b = this.c;
    }

    @Override // agd
    public final void d(xed xedVar) {
        try {
            k(xedVar);
        } catch (DeadObjectException e) {
            a(agd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(agd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // ffd
    public final eb4[] f(xed xedVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((jfd) obj).a.b;
            default:
                jfd jfdVar = (jfd) xedVar.f.get((mc6) obj);
                if (jfdVar == null) {
                    return null;
                }
                return jfdVar.a.b;
        }
    }

    @Override // ffd
    public final boolean g(xed xedVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((jfd) obj).a.c;
            default:
                jfd jfdVar = (jfd) xedVar.f.get((mc6) obj);
                return jfdVar != null && jfdVar.a.c;
        }
    }

    @Override // ffd
    public final int h(xed xedVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((jfd) obj).a.d;
            default:
                jfd jfdVar = (jfd) xedVar.f.get((mc6) obj);
                if (jfdVar != null) {
                    return jfdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(xed xedVar) {
        switch (this.c) {
            case 0:
                jfd jfdVar = (jfd) this.d;
                kfd kfdVar = jfdVar.a;
                kfdVar.e.a.accept(xedVar.b, this.b);
                mc6 mc6Var = kfdVar.a.b;
                if (mc6Var != null) {
                    xedVar.f.put(mc6Var, jfdVar);
                    break;
                }
                break;
            default:
                jfd jfdVar2 = (jfd) xedVar.f.remove((mc6) this.d);
                if (jfdVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                    break;
                } else {
                    ((fg9) jfdVar2.b.c).b.accept(xedVar.b, this.b);
                    jfdVar2.a.a.b = null;
                    break;
                }
        }
    }

    public vfd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public vfd(jfd jfdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = jfdVar;
    }

    private final /* bridge */ /* synthetic */ void i(bec becVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(bec becVar, boolean z) {
    }
}
