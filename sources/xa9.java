// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xa9 extends an9 {
    public final Context c;
    public final /* synthetic */ za9 d;

    public xa9(za9 za9Var, Context context) {
        this.d = za9Var;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int b = co9Var.b();
        za9 za9Var = this.d;
        if (b == za9Var.J) {
            return za9Var.r;
        }
        if (co9Var.b() == za9Var.b0) {
            return true;
        }
        switch (co9Var.f) {
        }
        return za9Var.r;
    }

    @Override // gn9
    public final int b() {
        return this.d.d0;
    }

    @Override // gn9
    public final int d(int i) {
        za9 za9Var = this.d;
        if (i == za9Var.x || i == za9Var.P || i == za9Var.Y || i == za9Var.U) {
            return 0;
        }
        if (i == za9Var.K || i == za9Var.L || i == za9Var.N || i == za9Var.M || i == za9Var.V || i == za9Var.W || i == za9Var.b0) {
            return 1;
        }
        if (i == za9Var.S || i == za9Var.a0 || i == za9Var.O || i == za9Var.X) {
            return 2;
        }
        if (i == za9Var.Z) {
            return 3;
        }
        if (i == za9Var.Q || i == za9Var.R) {
            return 4;
        }
        if (i == za9Var.y) {
            return 5;
        }
        if (i == za9Var.H || i == za9Var.c0) {
            return 6;
        }
        return (i == za9Var.I || i == za9Var.J || i == za9Var.T) ? 7 : 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject M0;
        int i6;
        int i7;
        za9 za9Var = this.d;
        f6c f6cVar = za9Var.e;
        long j = za9Var.h;
        long j2 = za9Var.f;
        int i8 = co9Var.f;
        View view = co9Var.a;
        switch (i8) {
            case 0:
                qq5 qq5Var = (qq5) view;
                if (i != za9Var.x) {
                    if (i != za9Var.P) {
                        if (i != za9Var.Y) {
                            if (i == za9Var.U) {
                                qq5Var.setText(on6.M0(2131742797, null));
                                break;
                            }
                        } else {
                            qq5Var.setText(on6.M0(2131747510, null));
                            break;
                        }
                    } else {
                        qq5Var.setText(on6.M0(2131746245, null));
                        break;
                    }
                } else {
                    qq5Var.setText(on6.M0(2131750401, null));
                    break;
                }
                break;
            case 1:
                z4c z4cVar = (z4c) view;
                String p = t38.p(j2, j, false);
                i2 = ((e) za9Var).currentAccount;
                SharedPreferences sharedPreferences = ep7.s1(i2).c4;
                if (i != za9Var.b0) {
                    m7c.X(z4cVar.getTextView(), j6c.A6, f6cVar);
                    if (i != za9Var.K) {
                        if (i != za9Var.V) {
                            if (i != za9Var.L) {
                                if (i != za9Var.N) {
                                    if (i != za9Var.M) {
                                        if (i == za9Var.W) {
                                            int f = ny6.f("calls_vibrate_", p, sharedPreferences, 0);
                                            if (f != 0 && f != 4) {
                                                if (f != 1) {
                                                    if (f != 2) {
                                                        if (f == 3) {
                                                            z4cVar.c(on6.M0(2131743136, null), on6.M0(2131748405, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        z4cVar.c(on6.M0(2131743136, null), on6.M0(2131743134, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    z4cVar.c(on6.M0(2131743136, null), on6.M0(2131744964, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                z4cVar.c(on6.M0(2131743136, null), on6.M0(2131743135, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int f2 = ny6.f("smart_max_count_", p, sharedPreferences, 2);
                                        int f3 = ny6.f("smart_delay_", p, sharedPreferences, v18.J2);
                                        if (f2 != 0) {
                                            z4cVar.c(on6.M0(2131744898, null), on6.a0("SmartNotificationsInfo", null, 2131744896, Integer.valueOf(f2), on6.G(f3 / 60, "Minutes", new Object[0])), false, za9Var.N != -1);
                                            break;
                                        } else {
                                            z4cVar.c(on6.M0(2131744898, null), on6.M0(2131744897, null), false, za9Var.N != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int f4 = ny6.f("priority_", p, sharedPreferences, 3);
                                    if (f4 != 0) {
                                        if (f4 != 1 && f4 != 2) {
                                            if (f4 != 3) {
                                                if (f4 != 4) {
                                                    if (f4 == 5) {
                                                        z4cVar.c(on6.M0(2131747512, null), on6.M0(2131747487, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    z4cVar.c(on6.M0(2131747512, null), on6.M0(2131747488, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                z4cVar.c(on6.M0(2131747512, null), on6.M0(2131747486, null), false, false);
                                                break;
                                            }
                                        } else {
                                            z4cVar.c(on6.M0(2131747512, null), on6.M0(2131747485, null), false, false);
                                            break;
                                        }
                                    } else {
                                        z4cVar.c(on6.M0(2131747512, null), on6.M0(2131747489, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int f5 = ny6.f("vibrate_", p, sharedPreferences, 0);
                                if (f5 != 0 && f5 != 4) {
                                    if (f5 != 1) {
                                        if (f5 != 2) {
                                            if (f5 == 3) {
                                                String M02 = on6.M0(2131743136, null);
                                                String M03 = on6.M0(2131748405, null);
                                                if (za9Var.M == -1 && za9Var.N == -1) {
                                                    r11 = false;
                                                }
                                                z4cVar.c(M02, M03, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M04 = on6.M0(2131743136, null);
                                            String M05 = on6.M0(2131743134, null);
                                            if (za9Var.M == -1 && za9Var.N == -1) {
                                                r11 = false;
                                            }
                                            z4cVar.c(M04, M05, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M06 = on6.M0(2131743136, null);
                                        String M07 = on6.M0(2131744964, null);
                                        if (za9Var.M == -1 && za9Var.N == -1) {
                                            r11 = false;
                                        }
                                        z4cVar.c(M06, M07, false, r11);
                                        break;
                                    }
                                } else {
                                    String M08 = on6.M0(2131743136, null);
                                    String M09 = on6.M0(2131743135, null);
                                    if (za9Var.M == -1 && za9Var.N == -1) {
                                        r11 = false;
                                    }
                                    z4cVar.c(M08, M09, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(y40.i("ringtone_", p), on6.M0(2131751558, null));
                            if (string.equals("NoSound")) {
                                string = on6.M0(2131747761, null);
                            }
                            z4cVar.c(on6.M0(2131742759, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(y40.i("sound_", p), on6.M0(2131744878, null));
                        long j3 = sharedPreferences.getLong("sound_document_id_" + p, 0L);
                        if (j3 != 0) {
                            TLRPC.Document c = za9Var.getMediaDataController().D0.c(j3);
                            string2 = c == null ? on6.M0(2131751638, null) : l48.n0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = on6.M0(2131747761, null);
                        } else if (string2.equals("Default")) {
                            string2 = on6.M0(2131744878, null);
                        }
                        z4cVar.c(on6.M0(2131744881, null), string2, false, true);
                        break;
                    }
                } else {
                    z4cVar.b(on6.M0(2131745707, null), false);
                    m7c.X(z4cVar.getTextView(), j6c.k7, f6cVar);
                    break;
                }
                break;
            case 2:
                r3c r3cVar = (r3c) view;
                r3cVar.setFixedSize(0);
                if (i != za9Var.S) {
                    if (i != za9Var.a0) {
                        if (i != za9Var.O) {
                            if (i == za9Var.X) {
                                r3cVar.setText(on6.M0(2131742762, null));
                                break;
                            }
                        } else if (za9Var.N != -1) {
                            r3cVar.setText(on6.M0(2131746477, null));
                            break;
                        } else {
                            r3cVar.setText("");
                            break;
                        }
                    } else {
                        r3cVar.setText(on6.M0(2131747508, null));
                        break;
                    }
                } else {
                    r3cVar.setText(on6.M0(2131746244, null));
                    break;
                }
                break;
            case 3:
                h3c h3cVar = (h3c) view;
                String p2 = t38.p(j2, j, false);
                i3 = ((e) za9Var).currentAccount;
                SharedPreferences sharedPreferences2 = ep7.s1(i3).c4;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(p2);
                int f6 = sharedPreferences2.contains(sb.toString()) ? ny6.f("color_", p2, sharedPreferences2, -16776961) : gl3.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (h3c.f[i9] == f6) {
                            f6 = h3c.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                h3cVar.b(f6, on6.M0(2131747509, null), false);
                break;
            case 4:
                ii9 ii9Var = (ii9) view;
                i4 = ((e) za9Var).currentAccount;
                SharedPreferences sharedPreferences3 = ep7.s1(i4).c4;
                int f7 = ny6.f("popup_", t38.p(j2, j, false), sharedPreferences3, 0);
                if (f7 == 0) {
                    f7 = sharedPreferences3.getInt(gl3.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != za9Var.Q) {
                    if (i == za9Var.R) {
                        ii9Var.c(on6.M0(2131746706, null), f7 == 2, false);
                        ii9Var.setTag(2);
                        break;
                    }
                } else {
                    ii9Var.c(on6.M0(2131746705, null), f7 == 1, true);
                    ii9Var.setTag(1);
                    break;
                }
                break;
            case 5:
                vtc vtcVar = (vtc) view;
                if (gl3.D(j2)) {
                    i6 = ((e) za9Var).currentAccount;
                    M0 = ep7.s1(i6).X1(Long.valueOf(j2));
                } else {
                    i5 = ((e) za9Var).currentAccount;
                    M0 = ep7.s1(i5).M0(Long.valueOf(-j2));
                }
                vtcVar.a(null, M0);
                break;
            case 6:
                aua auaVar = (aua) view;
                boolean z = i > 0;
                r11 = i < za9Var.d0 - 1;
                if (auaVar.c != z || auaVar.d != r11) {
                    auaVar.c = z;
                    auaVar.d = r11;
                    int i10 = auaVar.b;
                    if (i10 != 0) {
                        auaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        auaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                f3c f3cVar = (f3c) view;
                i7 = ((e) za9Var).currentAccount;
                SharedPreferences sharedPreferences4 = ep7.s1(i7).c4;
                if (i != za9Var.I) {
                    if (i != za9Var.J) {
                        if (i == za9Var.T) {
                            String i11 = y40.i("stories_", t38.p(j2, j, false));
                            if (za9Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            f3cVar.f(on6.M0(2131744268, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String p3 = t38.p(j2, j, false);
                        f3cVar.f(on6.M0(2131748219, null), sharedPreferences4.getBoolean("content_preview_" + p3, true), true);
                        break;
                    }
                } else {
                    f3cVar.f(on6.M0(2131747530, null), za9Var.r, true);
                    break;
                }
                break;
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View qq5Var;
        f6c f6cVar = this.d.e;
        Context context = this.c;
        switch (i) {
            case 0:
                qq5Var = new qq5(context, f6cVar);
                m7c.h(j6c.X5, f6cVar, qq5Var);
                break;
            case 1:
                qq5Var = new z4c(0, f6cVar, context);
                m7c.h(j6c.X5, f6cVar, qq5Var);
                break;
            case 2:
                qq5Var = new r3c(context, f6cVar);
                break;
            case 3:
                qq5Var = new h3c(context, f6cVar);
                m7c.h(j6c.X5, f6cVar, qq5Var);
                break;
            case 4:
                qq5Var = new ii9(context, f6cVar);
                m7c.h(j6c.X5, f6cVar, qq5Var);
                break;
            case 5:
                qq5Var = new vtc(context, f6cVar);
                m7c.h(j6c.X5, f6cVar, qq5Var);
                break;
            case 6:
                qq5Var = new aua(context, (le9) null);
                break;
            default:
                qq5Var = new f3c(context, f6cVar);
                m7c.h(j6c.X5, f6cVar, qq5Var);
                break;
        }
        return ny6.g(qq5Var, qq5Var, -1, -2);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        int i = co9Var.f;
        View view = co9Var.a;
        za9 za9Var = this.d;
        if (i == 0) {
            ((qq5) view).a(null, za9Var.r);
            return;
        }
        if (i == 1) {
            z4c z4cVar = (z4c) view;
            if (co9Var.b() == za9Var.b0) {
                z4cVar.a(null, true);
                return;
            } else {
                z4cVar.a(null, za9Var.r);
                return;
            }
        }
        if (i == 2) {
            ((r3c) view).c(null, za9Var.r);
            return;
        }
        if (i == 3) {
            ((h3c) view).a(null, za9Var.r);
            return;
        }
        if (i == 4) {
            ((ii9) view).b(null, za9Var.r);
            return;
        }
        if (i != 7) {
            return;
        }
        f3c f3cVar = (f3c) view;
        if (co9Var.b() == za9Var.J) {
            f3cVar.e(null, za9Var.r);
        } else if (co9Var.b() == za9Var.T) {
            f3cVar.e(null, za9Var.r);
        } else {
            f3cVar.e(null, true);
        }
    }
}
