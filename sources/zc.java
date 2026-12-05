// default package

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zc extends Handler {
    public final /* synthetic */ byte a = 0;
    public WeakReference b;

    public zc(of9 of9Var) {
        this.b = new WeakReference(of9Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        g07 g07Var;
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
                of9 of9Var = (of9) this.b.get();
                if (of9Var != null) {
                    SparseArray sparseArray = of9Var.n;
                    uf9 uf9Var = of9Var.r;
                    ArrayList arrayList = uf9Var.w;
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle peekData = message.peekData();
                    int i5 = 0;
                    pf9 pf9Var = null;
                    pf9 pf9Var2 = null;
                    switch (i2) {
                        case 0:
                            if (i3 == of9Var.h) {
                                of9Var.h = 0;
                                if (uf9Var.E == of9Var) {
                                    uf9Var.q();
                                }
                            }
                            if (((rf9) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                rf9.a(null, null);
                                break;
                            }
                            break;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (of9Var.f == 0 && i3 == of9Var.h && i4 >= 1) {
                                    of9Var.h = 0;
                                    of9Var.f = i4;
                                    hr4 a = hr4.a(bundle);
                                    if (uf9Var.E == of9Var) {
                                        uf9Var.g(a);
                                    }
                                    if (uf9Var.E == of9Var) {
                                        uf9Var.F = true;
                                        int size = arrayList.size();
                                        while (i5 < size) {
                                            ((pf9) arrayList.get(i5)).b(uf9Var.E);
                                            i5++;
                                        }
                                        oz6 oz6Var = (oz6) uf9Var.h;
                                        if (oz6Var != null) {
                                            of9 of9Var2 = uf9Var.E;
                                            int i6 = of9Var2.d;
                                            of9Var2.d = i6 + 1;
                                            of9Var2.b(10, i6, 0, oz6Var.a, null);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                rf9 rf9Var = (rf9) sparseArray.get(i3);
                                if (rf9Var != null) {
                                    sparseArray.remove(i3);
                                    rf9Var.b(bundle2);
                                    break;
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                String string = peekData != null ? peekData.getString("error") : null;
                                Bundle bundle3 = (Bundle) obj;
                                if (((rf9) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    rf9.a(string, bundle3);
                                    break;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (of9Var.f != 0) {
                                    hr4 a2 = hr4.a(bundle4);
                                    if (uf9Var.E == of9Var) {
                                        uf9Var.g(a2);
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
                                rf9 rf9Var2 = (rf9) sparseArray.get(i3);
                                if (!bundle5.containsKey("routeId")) {
                                    rf9Var2.getClass();
                                    rf9.a("DynamicGroupRouteController is created without valid route id.", bundle5);
                                    break;
                                } else {
                                    sparseArray.remove(i3);
                                    rf9Var2.b(bundle5);
                                    break;
                                }
                            }
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (of9Var.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    mz6 mz6Var = bundle7 != null ? new mz6(bundle7) : null;
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    int size2 = parcelableArrayList.size();
                                    int i7 = 0;
                                    while (i7 < size2) {
                                        Object obj2 = parcelableArrayList.get(i7);
                                        i7++;
                                        Bundle bundle8 = (Bundle) obj2;
                                        if (bundle8 == null) {
                                            g07Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            g07Var = new g07(bundle9 != null ? new mz6(bundle9) : null, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(g07Var);
                                    }
                                    if (uf9Var.E == of9Var) {
                                        int size3 = arrayList.size();
                                        while (true) {
                                            if (i5 < size3) {
                                                Object obj3 = arrayList.get(i5);
                                                i5++;
                                                pf9 pf9Var3 = (pf9) obj3;
                                                if (pf9Var3.a() == i4) {
                                                    pf9Var2 = pf9Var3;
                                                }
                                            }
                                        }
                                        if (pf9Var2 instanceof sf9) {
                                            ((sf9) pf9Var2).l(mz6Var, arrayList2);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 8:
                            if (uf9Var.E == of9Var) {
                                int size4 = arrayList.size();
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList.get(i5);
                                        i5++;
                                        pf9 pf9Var4 = (pf9) obj4;
                                        if (pf9Var4.a() == i4) {
                                            pf9Var = pf9Var4;
                                        }
                                    }
                                }
                                r58 r58Var = uf9Var.G;
                                if (r58Var != null && (pf9Var instanceof i07)) {
                                    i07 i07Var = (i07) pf9Var;
                                    t35 t35Var = (t35) ((wg3) r58Var.b).c;
                                    if (t35Var.e == i07Var) {
                                        t35Var.i(t35Var.c(), 2);
                                    }
                                }
                                arrayList.remove(pf9Var);
                                pf9Var.c();
                                uf9Var.r();
                                break;
                            }
                            break;
                    }
                    int i8 = uf9.H;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zc() {
    }
}
