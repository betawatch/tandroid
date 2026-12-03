// default package

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zc extends Handler {
    public final /* synthetic */ byte a = 0;
    public WeakReference b;

    public zc(je9 je9Var) {
        this.b = new WeakReference(je9Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        vz6 vz6Var;
        switch (this.a) {
            case 0:
                int i = message.what;
                if (i != -3 && i != -2 && i != -1) {
                    if (i == 1) {
                        ((DialogInterface) message.obj).dismiss();
                        break;
                    }
                } else {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.b.get(), message.what);
                    break;
                }
                break;
            default:
                je9 je9Var = (je9) this.b.get();
                if (je9Var != null) {
                    SparseArray sparseArray = je9Var.n;
                    pe9 pe9Var = je9Var.r;
                    ArrayList arrayList = pe9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    ke9 ke9Var = null;
                    ke9 ke9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == je9Var.h) {
                                je9Var.h = 0;
                                if (pe9Var.E == je9Var) {
                                    pe9Var.q();
                                }
                            }
                            if (((me9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                me9.a(null, null);
                                break;
                            }
                            break;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (je9Var.f == 0 && i3 == je9Var.h && i4 >= 1) {
                                    je9Var.h = 0;
                                    je9Var.f = i4;
                                    zq4 a = zq4.a(bundle);
                                    if (pe9Var.E == je9Var) {
                                        pe9Var.g(a);
                                    }
                                    if (pe9Var.E == je9Var) {
                                        pe9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((ke9) arrayList.get(i5)).b(pe9Var.E);
                                            i5++;
                                        }
                                        dz6 dz6Var = (dz6) pe9Var.h;
                                        if (dz6Var != null) {
                                            je9 je9Var2 = pe9Var.E;
                                            int i6 = je9Var2.d;
                                            je9Var2.d = i6 + 1;
                                            je9Var2.b(10, i6, 0, dz6Var.a, null);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                me9 me9Var = (me9) sparseArray.get(i3);
                                if (me9Var != null) {
                                    sparseArray.remove(i3);
                                    me9Var.b(bundle2);
                                    break;
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                String string = peekData != null ? peekData.getString("error") : null;
                                Bundle bundle3 = (Bundle) obj;
                                if (((me9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    me9.a(string, bundle3);
                                    break;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (je9Var.f != 0) {
                                    zq4 a2 = zq4.a(bundle4);
                                    if (pe9Var.E == je9Var) {
                                        pe9Var.g(a2);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 6:
                            if (!(obj instanceof Bundle)) {
                                Log.w("MediaRouteProviderProxy", "No further information on the dynamic group controller");
                                break;
                            } else {
                                Bundle bundle5 = (Bundle) obj;
                                me9 me9Var2 = (me9) sparseArray.get(i3);
                                if (!bundle5.containsKey("routeId")) {
                                    me9Var2.getClass();
                                    me9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                } else {
                                    sparseArray.remove(i3);
                                    me9Var2.b(bundle5);
                                    break;
                                }
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (je9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    bz6 bz6Var = bundle7 != null ? new bz6(bundle7) : null;
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    int size2 = parcelableArrayList.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        Object obj2 = parcelableArrayList.get(i7);
                                        i7++;
                                        Bundle bundle8 = (Bundle) obj2;
                                        if (bundle8 == null) {
                                            vz6Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            vz6Var = new vz6(bundle9 != null ? new bz6(bundle9) : null, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(vz6Var);
                                    }
                                    if (pe9Var.E == je9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                ke9 ke9Var3 = (ke9) obj3;
                                                if (ke9Var3.a() == i4) {
                                                    ke9Var2 = ke9Var3;
                                                }
                                            }
                                        }
                                        if (ke9Var2 instanceof ne9) {
                                            ((ne9) ke9Var2).l(bz6Var, arrayList2);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 8:
                            if (pe9Var.E == je9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        ke9 ke9Var4 = (ke9) obj4;
                                        if (ke9Var4.a() == i4) {
                                            ke9Var = ke9Var4;
                                        }
                                    }
                                }
                                i48 i48Var = pe9Var.G;
                                if (i48Var != null && (ke9Var instanceof xz6)) {
                                    xz6 xz6Var = (xz6) ke9Var;
                                    l35 l35Var = (l35) ((xg3) i48Var.b).c;
                                    if (l35Var.e == xz6Var) {
                                        l35Var.i(l35Var.c(), 2);
                                    }
                                }
                                arrayList.remove(ke9Var);
                                ke9Var.c();
                                pe9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = pe9.H;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zc() {
    }
}
